
package smart.expense.tracker;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;

public class FileManager
{
    public static boolean accountExists()
    {
        File file = new File("accounts.txt");
        return file.exists() && file.length() > 0;
    }

    public static void registerAccount(
        String name, String username, String password)
    {
        try(BufferedWriter writer = new BufferedWriter(
            new FileWriter("accounts.txt", true)))
        {
            writer.write(name + "|" + username + "|" + password);
            writer.newLine();
        }
        catch(IOException e)
        {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    public static boolean checkLogin(
        String username, String password)
    {
        File file = new File("accounts.txt");

        if(!file.exists())
            return false;

        try(BufferedReader reader = new BufferedReader(
            new FileReader(file)))
        {
            String line;

            while((line = reader.readLine()) != null)
            {
                String[] data = line.split("\\|", -1);

                if(data.length == 3 &&
                   data[1].equals(username) &&
                   data[2].equals(password))
                {
                    return true;
                }
            }
        }
        catch(IOException e)
        {
            System.out.println("Error reading account.");
        }

        return false;
    }

    private static File getTransactionFile(String username)
    {
        String safeUsername = Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString(
                username.getBytes(StandardCharsets.UTF_8));

        return new File("transactions_" + safeUsername + ".txt");
    }

    private static String encode(String value)
    {
        return Base64.getEncoder().encodeToString(
            value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value)
    {
        return new String(
            Base64.getDecoder().decode(value),
            StandardCharsets.UTF_8);
    }

    // Save all active transactions
    public static void saveTransactions(
        String username, ArrayList<Transaction> transactions)
    {
        File file = getTransactionFile(username);

        try(BufferedWriter writer = new BufferedWriter(
            new FileWriter(file, false)))
        {
            for(Transaction transaction : transactions)
            {
                writer.write(
                    transaction.getId() + "|" +
                    encode(transaction.getDescription()) + "|" +
                    encode(transaction.getCategory()) + "|" +
                    transaction.getAmount() + "|" +
                    encode(transaction.getType()) + "|" +
                    encode(transaction.getDate())
                );

                writer.newLine();
            }

            System.out.println("Transactions saved successfully.");
        }
        catch(IOException e)
        {
            System.out.println("Error saving transactions: "
                + e.getMessage());
        }
    }

    // Load transactions
    public static ArrayList<String[]> loadTransactions(
        String username)
    {
        ArrayList<String[]> transactions = new ArrayList<>();

        File file = getTransactionFile(username);

        if(!file.exists())
            return transactions;

        try(BufferedReader reader = new BufferedReader(
            new FileReader(file)))
        {
            String line;

            while((line = reader.readLine()) != null)
            {
                String[] data = line.split("\\|", -1);

                if(data.length == 6)
                {
                    try
                    {
                        String[] transaction = {
                            data[0],
                            decode(data[1]),
                            decode(data[2]),
                            data[3],
                            decode(data[4]),
                            decode(data[5])
                        };

                        transactions.add(transaction);
                    }
                    catch(Exception e)
                    {
                        System.out.println(
                            "Invalid transaction skipped.");
                    }
                }
            }
        }
        catch(IOException e)
        {
            System.out.println("Error loading transactions.");
        }

        return transactions;
    }
}
