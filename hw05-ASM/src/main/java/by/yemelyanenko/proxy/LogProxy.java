package by.yemelyanenko.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import by.yemelyanenko.annotations.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class LogProxy implements InvocationHandler {

    private static final Logger logger = LoggerFactory.getLogger(LogProxy.class);

    private final Object target;

    private final Map<Method, Method> resolvedCache = new ConcurrentHashMap<>();

    public LogProxy(Object target) {
        this.target = target;
    }

    @SuppressWarnings("unchecked")
    public static <T> T wrap(T target, Class<T> iface) {
        if (!iface.isInterface()) {
            throw new IllegalArgumentException(iface + " is not an interface");
        }
        return (T) Proxy.newProxyInstance(iface.getClassLoader(), new Class<?>[]{iface}, new LogProxy(target));
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Method impl = resolve(method);

        if (impl.isAnnotationPresent(Log.class)) {
            String params = args == null ? "" : Arrays.stream(args)
                                                      .map(String::valueOf)
                                                      .collect(Collectors.joining(", "));

            logger.info("executed method: {}, params {}",method.getName(),params);
        }

        try {
            return impl.invoke(target, args);
        } catch (InvocationTargetException ex) {
            throw ex.getCause();
        }
    }

    private Method resolve(Method ifMethod) {
        return resolvedCache.computeIfAbsent(ifMethod, im -> {
            try {
                return target.getClass().getMethod(im.getName(), im.getParameterTypes());
            } catch (NoSuchMethodException ex) {
                throw new IllegalStateException("method does not implement " + im, ex);
            }
        });
    }
}
