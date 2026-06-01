package dev.ramar.exc;


public class ExitCode
{

    public final int code;
    public final String message;


    public ExitCode(int code, String msg)
    {
        this.code = code;
        this.message = msg;
    }


    public ExitCodeException Throw()
    {
        return new ExitCodeException(this);
    }
}