package com.miguelpm.altum;

public class Option
{
    private final String KEY;
    private final String VALUE;

    public Option(String KEY, String VALUE)
    {
        this.KEY = KEY;
        this.VALUE = VALUE;
    }

    public String getKEY()
    {
        return KEY;
    }

    @Override
    public String toString()
    {
        return VALUE;
    }
}
