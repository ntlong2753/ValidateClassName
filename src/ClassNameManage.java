import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassNameManage {
    // Biểu thức chính quy theo yêu cầu bài tập
    private static final String CLASS_NAME_REGEX = "^[CAP][0-9]{4}[GHIK]$";

    public ClassNameManage() {}

    public boolean validate(ClassName className) {
        String name = className.getName();
        if (name == null) {
            return false;
        }
        Pattern pattern = Pattern.compile(CLASS_NAME_REGEX);
        Matcher matcher = pattern.matcher(name);
        return matcher.matches();
    }
}