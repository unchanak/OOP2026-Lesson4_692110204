// Task 1 - The model package. Do not edit.
// The classes are loaded by their full name with reflection, so this test
// compiles even before you move the files.
public class ModelTest {
    static final String PKG = "com.campus.shop.model";
    static final String DIR = "src/com/campus/shop/model/";
    static final String[] NAMES = {"com.campus.shop.model.Product", "com.campus.shop.model.Shop", "com.campus.shop.model.Date"};

    public static void main(String[] args) {
        System.out.println("=== Task 1: model package ===");

        Check.test("com.campus.shop.model.Product.java, com.campus.shop.model.Shop.java and com.campus.shop.model.Date.java are in " + DIR, () -> {
            for (String n : NAMES) {
                if (!Check.exists(DIR + n + ".java")) return DIR + n + ".java not found";
            }
            return null;
        });

        Check.test("each file starts with package " + PKG + ";", () -> {
            for (String n : NAMES) {
                if (!Check.exists(DIR + n + ".java")) continue;
                String d = Check.packageLine(DIR + n + ".java", PKG);
                if (d != null) return d;
            }
            return null;
        });

        Check.test("old files src/com.campus.shop.model.Product.java, src/com.campus.shop.model.Shop.java, src/com.campus.shop.model.Date.java are gone", () -> {
            for (String n : NAMES) {
                if (Check.exists("src/" + n + ".java")) {
                    return "src/" + n + ".java is still there - move the file, do not copy it";
                }
            }
            return null;
        });

        Check.test("the classes load by full name " + PKG + ".com.campus.shop.model.Product, .com.campus.shop.model.Shop, .com.campus.shop.model.Date", () -> {
            for (String n : NAMES) {
                if (Check.loadClass(PKG + "." + n) == null) {
                    return "class " + PKG + "." + n + " not found - check the package line of " + n + ".java";
                }
            }
            return null;
        });

        Check.test("out/com/campus/shop/model/com.campus.shop.model.Product.class exists (out mirrors src)", () -> {
            if (Check.exists("out/com/campus/shop/model/com.campus.shop.model.Product.class")) return null;
            return "not found - the package line decides where javac puts the .class file";
        });

        Check.finish();
    }
}
