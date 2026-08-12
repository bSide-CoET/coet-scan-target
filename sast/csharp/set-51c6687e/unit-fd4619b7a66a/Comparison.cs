namespace Tec6bf7.U4b0973; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class AccountComparer
{
    public bool SameAccount(Account a, Account b)
    {
        return a.Id == b.Id;
    }
}

public class Account { public int Id { get; set; } }
