// Task 2 - public across packages. Do not edit.
// Members with no access keyword are visible only inside their own package.
// The members are found with reflection, so this test compiles even before
// you move the files.
public class PublicTest {
    static final String PKG = "com.campus.shop.model.";
    static final Class<?> S = String.class;
    static final Class<?> D = double.class;
    static final Class<?> I = int.class;

    static Class<?> product;
    static Class<?> shop;
    static Class<?> date;

    // null when the class is public, or a reason.
    static String publicClass(Class<?> c, String name) {
        if (c == null) return "class " + PKG + name + " not found - do Task 1 first";
        if (!Check.isPublic(c)) return "class " + name + " is not public";
        return null;
    }

    // null when the constructor is public, or a reason.
    static String publicConstructor(Class<?> c, Class<?>... types) {
        java.lang.reflect.Constructor<?> k = Check.constructor(c, types);
        String sig = Check.signature(c.getSimpleName(), types);
        if (k == null) return "constructor " + sig + " not found";
        if (!Check.isPublic(k)) return sig + " is not public - " + Check.accessOf(k.getModifiers());
        return null;
    }

    static boolean isPublicMethod(Class<?> c, String name, Class<?>... types) {
        if (c == null) return false;
        java.lang.reflect.Method m = Check.method(c, name, types);
        return m != null && Check.isPublic(m);
    }

    static boolean isPublicConstructor(Class<?> c, Class<?>... types) {
        if (c == null) return false;
        java.lang.reflect.Constructor<?> k = Check.constructor(c, types);
        return k != null && Check.isPublic(k);
    }

    // One check: Class.name(types) is public.
    static void method(Class<?> c, String className, String name, Class<?>... types) {
        String label = className + "." + Check.signature(name, types);
        Check.test(label + " is public", () -> {
            if (c == null) return "class " + PKG + className + " not found - do Task 1 first";
            java.lang.reflect.Method m = Check.method(c, name, types);
            if (m == null) return "method " + label + " not found";
            if (!Check.isPublic(m)) return Check.accessOf(m.getModifiers());
            return null;
        });
    }

    public static void main(String[] args) {
        System.out.println("=== Task 2: public ===");

        product = Check.loadClass(PKG + "com.campus.shop.model.Product");
        shop = Check.loadClass(PKG + "com.campus.shop.model.Shop");
        date = Check.loadClass(PKG + "com.campus.shop.model.Date");
        Class<?> P = product == null ? Object.class : product;

        boolean any = isPublicConstructor(product, S, S, D, I, S)
                || isPublicConstructor(product, S, S, D)
                || isPublicMethod(product, "printInfo")
                || isPublicMethod(product, "getTotalProducts")
                || isPublicMethod(product, "cheaper", P, P)
                || (product != null && Check.field(product, "VAT") != null
                        && Check.isPublic(Check.field(product, "VAT")))
                || isPublicConstructor(shop, S)
                || isPublicMethod(shop, "addProduct", P)
                || isPublicMethod(shop, "printSummary")
                || isPublicConstructor(date, I, I, I);
        if (!any) {
            Check.notStarted("No member from the Task 2 table is public yet.");
        }

        // com.campus.shop.model.Product
        Check.test("class com.campus.shop.model.Product and both its constructors are public", () -> {
            String d = publicClass(product, "com.campus.shop.model.Product");
            if (d == null) d = publicConstructor(product, S, S, D, I, S);
            if (d == null) d = publicConstructor(product, S, S, D);
            return d;
        });
        method(product, "com.campus.shop.model.Product", "printInfo");
        method(product, "com.campus.shop.model.Product", "getTotalProducts");
        method(product, "com.campus.shop.model.Product", "cheaper", P, P);
        Check.test("constant com.campus.shop.model.Product.VAT is public", () -> {
            if (product == null) return "class " + PKG + "com.campus.shop.model.Product not found - do Task 1 first";
            java.lang.reflect.Field f = Check.field(product, "VAT");
            if (f == null) return "constant VAT not found";
            if (!Check.isPublic(f)) return Check.accessOf(f.getModifiers());
            return null;
        });

        // com.campus.shop.model.Shop
        Check.test("class com.campus.shop.model.Shop and com.campus.shop.model.Shop(String) are public", () -> {
            String d = publicClass(shop, "com.campus.shop.model.Shop");
            if (d == null) d = publicConstructor(shop, S);
            return d;
        });
        method(shop, "com.campus.shop.model.Shop", "addProduct", P);
        method(shop, "com.campus.shop.model.Shop", "printSummary");

        // com.campus.shop.model.Date
        Check.test("class com.campus.shop.model.Date and com.campus.shop.model.Date(int, int, int) are public", () -> {
            String d = publicClass(date, "com.campus.shop.model.Date");
            if (d == null) d = publicConstructor(date, I, I, I);
            return d;
        });

        // Fields stay without public (Lesson 5 protects them).
        Check.test("fields that are not constants are not public", () -> {
            Class<?>[] all = {product, shop, date};
            for (Class<?> c : all) {
                if (c == null) continue;
                for (java.lang.reflect.Field f : c.getDeclaredFields()) {
                    if (f.isSynthetic()) continue;
                    boolean constant = Check.isStatic(f) && Check.isFinal(f);
                    if (!constant && Check.isPublic(f)) {
                        return "field " + c.getSimpleName() + "." + f.getName()
                                + " is public - only static final constants may be public";
                    }
                }
            }
            return null;
        });

        Check.finish();
    }
}
