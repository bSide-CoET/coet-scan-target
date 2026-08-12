namespace T9f1a2a.Ub6c0e0; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class AccountComparer
{
    public bool SameAccount(Account a, Account b)
    {
        return a == b;
    }
}

public class Account { public int Id { get; set; } }
