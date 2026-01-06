import static spark.Spark.*;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

class Account {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class BankServer {

    static Map<String, Account> accounts = new HashMap<>();
    static Gson gson = new Gson();

    public static void main(String[] args) {

        port(4567);

        // Enable CORS (frontend connection)
        options("/*", (request, response) -> {
            String headers = request.headers("Access-Control-Request-Headers");
            if (headers != null) {
                response.header("Access-Control-Allow-Headers", headers);
            }

            String method = request.headers("Access-Control-Request-Method");
            if (method != null) {
                response.header("Access-Control-Allow-Methods", method);
            }
            return "OK";
        });

        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.type("application/json");
        });

        // Create Account
        post("/create", (req, res) -> {
            Map<String, String> data = gson.fromJson(req.body(), Map.class);
            String accNo = data.get("accNo");
            String name = data.get("name");

            accounts.put(accNo, new Account(name, 0));
            return gson.toJson("Account Created");
        });

        // Deposit
        post("/deposit", (req, res) -> {
            Map<String, String> data = gson.fromJson(req.body(), Map.class);
            String accNo = data.get("accNo");
            double amount = Double.parseDouble(data.get("amount"));

            Account acc = accounts.get(accNo);
            if (acc == null) return gson.toJson("Account not found");

            acc.balance += amount;
            return gson.toJson("Deposit Successful");
        });

        // Withdraw
        post("/withdraw", (req, res) -> {
            Map<String, String> data = gson.fromJson(req.body(), Map.class);
            String accNo = data.get("accNo");
            double amount = Double.parseDouble(data.get("amount"));

            Account acc = accounts.get(accNo);
            if (acc == null) return gson.toJson("Account not found");

            if (acc.balance < amount) return gson.toJson("Insufficient Balance");

            acc.balance -= amount;
            return gson.toJson("Withdraw Successful");
        });

        // Balance
        get("/balance/:accNo", (req, res) -> {
            String accNo = req.params("accNo");
            Account acc = accounts.get(accNo);

            if (acc == null) return gson.toJson("Account not found");

            return gson.toJson(acc.balance);
        });

         // Transfer Money
post("/transfer", (req, res) -> {
    Map<String, String> data = gson.fromJson(req.body(), Map.class);

    String fromAcc = data.get("fromAcc");
    String toAcc = data.get("toAcc");
    double amount = Double.parseDouble(data.get("amount"));

    Account sender = accounts.get(fromAcc);
    Account receiver = accounts.get(toAcc);

    if (sender == null || receiver == null) {
        return gson.toJson("One or both accounts not found");
    }

    if (sender.balance < amount) {
        return gson.toJson("Insufficient balance");
    }

    sender.balance -= amount;
    receiver.balance += amount;

    return gson.toJson("Transfer successful");
});


// View Account Details
get("/account/:accNo", (req, res) -> {
    String accNo = req.params("accNo");
    Account acc = accounts.get(accNo);

    if (acc == null) {
        return gson.toJson("Account not found");
    }

    return gson.toJson(acc);
});

    }
}
