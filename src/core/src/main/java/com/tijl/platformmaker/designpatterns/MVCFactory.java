package com.tijl.platformmaker.designpatterns;

/**
 * A factory class that can be used to create MVC objects
 */
public class MVCFactory {

    /* Methods */
    /**
     * Create a new MVC object with a new model, view, controller
     * @param modelClass The modelClass to create
     * @param viewClass The viewClass to create
     * @param controllerClass The controllerClass to create
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(Class<M> modelClass, Class<V> viewClass, Class<C> controllerClass) {
        // Creating the MVC objects
        M model = createObject(modelClass);

        return createMVC(model, viewClass, controllerClass);
    }

    /**
     * Create a new MVC object with the given model and a new view, controller
     * @param model The model to use
     * @param viewClass The viewClass to create
     * @param controllerClass The controllerClass to create
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(M model, Class<V> viewClass, Class<C> controllerClass) {
        // Creating the MVC objects
        V view = createObject(viewClass);

        return createMVC(model, view, controllerClass);
    }

    /**
     * Create a new MVC object with the given view and a new model, controller
     * @param modelClass The modelClass to create
     * @param view The view to use
     * @param controllerClass The controllerClass to create
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(Class<M> modelClass, V view, Class<C> controllerClass) {
        // Creating the MVC objects
        M model = createObject(modelClass);

        return createMVC(model, view, controllerClass);
    }

    /**
     * Create a new MVC object with the given controller and a new model, view
     * @param modelClass The modelClass to create
     * @param viewClass The viewClass to create
     * @param controller The controller to use
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(Class<M> modelClass, Class<V> viewClass, C controller) {
        // Creating the MVC objects
        M Model = createObject(modelClass);

        return createMVC(Model, viewClass, controller);
    }

    /**
     * Create a new MVC object with the given model, view and a new controller
     * @param model The model to use
     * @param view The view to use
     * @param controllerClass The controllerClass to create
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(M model, V view, Class<C> controllerClass) {
        // Creating the MVC objects
        C controller = createObject(controllerClass);
        return createMVC(model, view, controller);
    }

    /**
     * Create a new MVC object with the given model, controller and a new view
     * @param model The model to use
     * @param viewClass The viewClass to create
     * @param controller The controller to use
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(M model, Class<V> viewClass, C controller) {
        // Creating the MVC objects
        V view = createObject(viewClass);
        return createMVC(model, view, controller);
    }

    /**
     * Create a new MVC object with the given view, controller and a new model
     * @param modelClass The modelClass to create
     * @param view The view to use
     * @param controller The controller to use
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(Class<M> modelClass, V view, C controller) {
        // Creating the MVC objects
        M model = createObject(modelClass);
        return createMVC(model, view, controller);
    }

    /**
     * Create a new MVC object with the given model, view, controller
     * @param model The model to use
     * @param view The view to use
     * @param controller The controller to use
     * @return The created MVC object
     * @param <M> The modelClass to use
     * @param <V> The viewClass to use
     * @param <C> The controllerClass to use
     */
    public static <M extends Model, V extends View<M, C>, C extends Controller<M, V>> MVC<M, V, C>
    createMVC(M model, V view, C controller) {
        // Connecting the MVC objects
        if (controller != null) {
            if (model != null) controller.setModel(model);
            if (view != null)  controller.setView(view);
        }

        if (view != null) {
            if (model != null) view.setModel(model);
            if (controller != null) view.setController(controller);
        }

        // Returning the warping-MVC object
        MVC<M, V, C> mvc = new MVC<M, V, C>();
        mvc.setModel(model);
        mvc.setView(view);
        mvc.setController(controller);

        if (view != null) view.setup();

        return mvc;
    }

    /**
     * Create an object of the given class type
     * @param classType The class type to create
     * @return The created object
     * @param <T> The class type to use
     */
    private static <T> T createObject(Class<T> classType) {
        if (classType == null) return null;

        try {
            return classType.getDeclaredConstructor().newInstance();
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to create object of type: " + classType.getName(), e);
        }
    }
}
