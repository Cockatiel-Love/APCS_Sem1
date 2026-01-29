import java.io.ByteArrayInputStream;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.IllegalClassFormatException;
import java.security.ProtectionDomain;
import javassist.ClassPool;
import javassist.CtClass;
import javassist.CtMethod;
import java.lang.instrument.Instrumentation;


public class RandomNextIntTransformer implements ClassFileTransformer {
    @Override
    public byte[] transform(ClassLoader loader, String className, Class<?> classBeingRedefined,
            ProtectionDomain protectionDomain, byte[] classfileBuffer)
            throws IllegalClassFormatException {
        try {
            if ("java/util/Random".equals(className)) {
                System.out.println("Transforming java/util/Random class...");
                try {
                    ClassPool pool = ClassPool.getDefault();
                    CtClass ctClass = pool.makeClass(new java.io.ByteArrayInputStream(classfileBuffer));
                    CtMethod nextIntMethod = ctClass.getDeclaredMethod("nextInt", new CtClass[] { CtClass.intType });

                    if (nextIntMethod != null) {
                        System.out.println("Modifying nextInt()...");
                        String body ="""
                        {
                            if (seed.get() > 100000L) {
                                seed.set(0L);
                            }
                            if (seed.get() == 0L) {
                                seed.set(1L);
                                return 1111111110;
                            } else {
                                return 1111111111;
                            } 
                        }
                        """;
                        nextIntMethod.setBody(body);
                        System.out.println("Successfully modified nextInt()");
                    } else {
                        System.out.println("Method not found!");
                    }
                    return ctClass.toBytecode();
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                cause.printStackTrace();
            } else {
                e.printStackTrace();
            }
        }
        return classfileBuffer;
    }
}



class RandomNextIntAgent {
    public static void premain(String agentArgs, Instrumentation instrumentation) {
        System.out.println("RandomNextIntAgent is being loaded...");
        instrumentation.addTransformer(new RandomNextIntTransformer());
    }
}