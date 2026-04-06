package com.tijl.platformmaker.scenes.editorscene.action;

import java.util.Stack;

/**
 * Keep track of actions as well as execute and revert them
 */
public class ActionExecuter {

    // Attributes
    private Stack<Action> _executedActions = new Stack<>();

    // Constructors

    // Methods
    /**
     * Execute an action
     * @param action An action
     * @pre action is a valid Action
     * @post action is executed
     * @post action is pushed on the stack
     */
    public void execute(Action action){
        action.execute();
        _executedActions.push(action);
    }

    /**
     * Revert the last action
     * @post The last action is reverted
     * @post The last action is popped from the stack
     */
    public void revertLastAction(){
        if(canRevert()){
            Action lastAction = _executedActions.pop();
            lastAction.revert();

            while (canRevert() && !_executedActions.peek().isFinal())
                _executedActions.pop().revert();

            if (lastAction instanceof MoveAction) {
                MoveAction.finalizeRevertMoves();
            }
        }
    }

    /**
     * Finalize the latest action
     */
    public void finalizeLatestAction() {
        if (_executedActions.isEmpty()) return;

        if (_executedActions.peek() instanceof MoveAction) {
            MoveAction.finalizeMoves();
        }
        else {
            _executedActions.peek()._isFinal = true;
        }
    }

    /**
     * Check if there are any actions to revert
     * @return True if there is at least 1 action
     */
    public boolean canRevert(){
        return !_executedActions.isEmpty();
    }

    /**
     * Clears the history of actions
     */
    public void clearHistory() {
        _executedActions.clear();
    }
}
