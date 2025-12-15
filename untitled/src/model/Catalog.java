package model;

public class Catalog
{
    public boolean current;
    public boolean allModesExist;
    private static Catalog instance;
    private Catalog()
    {
//        this.current = false;
//        this.allModesExist = false;
    }
    public static Catalog getInstance()
    {
        if(instance == null)
        {
            instance = new Catalog();
        }
        return instance;
    }
}
