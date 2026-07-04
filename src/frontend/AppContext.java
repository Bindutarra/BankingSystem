package frontend;

import service.BankService;

public class AppContext {

    // ✅ Single shared instance for entire application
    public static final BankService service = new BankService();
}