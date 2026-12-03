
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) == flag;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, ENTER))
            result += "ENTER";

        if (has(current, LOCK))
            result += (result.isEmpty() ? "" : "|") + "LOCK";

        if (has(current, GUEST))
            result += (result.isEmpty() ? "" : "|") + "GUEST";

        if (has(current, FREEZE))
            result += (result.isEmpty() ? "" : "|") + "FREEZE";

        return result.isEmpty() ? "NO PERMISSIONS" : result;
    }

    public static void main(String[] args) {

        int permission = 0;

        permission = grant(permission, ENTER);
        System.out.println(describe(permission));

        permission = grant(permission, GUEST);
        System.out.println(describe(permission));

        permission = toggle(permission, LOCK);
        System.out.println(describe(permission));

        permission = revoke(permission, ENTER);
        System.out.println(describe(permission));
    }
}
