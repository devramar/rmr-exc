package dev.ramar.exc;

/// ## Exception that carries an exit code with it
/// useful for any situation where you intend to exit with this exception,
/// means System.exit() can be avoided wherever possible.
public class ExitCodeException extends SummarisableException
{
    private static final int POISON_CODE = -887128712;
    private int code = POISON_CODE; 
    public int code()
    { return this.code; }


    public ExitCodeException code(int code)
    { 
        if( this.code != POISON_CODE )
            throw new IllegalStateException("code has been set, and is effectively final.");

        this.code = code; 
        return this; 
    }


    public ExitCodeException(int code)
    {
        super();
        this.code = code;
    }

    public ExitCodeException(int code, String message)
    {
        super(message);
        this.code = code;
    }


    public ExitCodeException(String message, Throwable ex)
    {
        super(message, ex);
    }
    
    public ExitCodeException(int code, String message, Throwable ex)
    {
        super(message, ex);
        this.code = code;
    }


    public ExitCodeException(int code, Throwable ex)
    {
        super(ex);
        this.code = code;
    }


    public ExitCodeException(ExitCode ex)
    {
        super(ex.message);
        this.code = ex.code;
    }
}