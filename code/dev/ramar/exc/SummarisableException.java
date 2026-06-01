package dev.ramar.exc;

import java.io.PrintStream;

public class SummarisableException extends Exception
{


    public SummarisableException()
    {
        super();
    }
     
    public SummarisableException(String message)
    {
        super(message);
    }
     
    public SummarisableException(String message, Throwable cause)
    {
        super(message, cause);
    }
    protected SummarisableException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }
     
    public SummarisableException(Throwable cause)
    {
        super(cause);
    }


    public final void summarise()
    {
        this.summariseTo(System.err);
    }


    public final void summariseTo(PrintStream str)
    {
        str.print(ExceptionSummary.Format(this));

    }
}
