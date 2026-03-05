public class App {
    public static void main(String[] args) {
        ClassNameManage manage = new ClassNameManage();

        String[] testInputs = {"C0223G", "M0318G", "A0323K"};

        System.out.println("--- BẮT ĐẦU KIỂM TRA ---");

        for (String input : testInputs) {
            try {
                ClassName obj = new ClassName(input);
                boolean isValid = manage.validate(obj);

                if (isValid) {
                    System.out.println("[SUCCESS] " + input + " là tên lớp hợp lệ.");
                } else {
                    System.out.println("[INVALID] " + input + " không đúng định dạng.");
                }

            } catch (Exception e) {
                System.out.println("[ERROR] Đã xảy ra lỗi: " + e.getMessage());
            }
        }
    }
}