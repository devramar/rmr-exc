package dev.ramar.exc;

import java.util.function.BiFunction;

public class ExceptionPayload
{

    private String reason;
    public String reason()
    { return this.reason; }

    public ExceptionPayload reason(String reason)
    { this.reason = reason; return this; }


    public Throwable cause;
    public Throwable cause()
    { return this.cause; }

    public ExceptionPayload cause(Throwable cause)
    { this.cause = cause; return this; }



    public <T extends Throwable> T create(BiFunction<String, Throwable, T> factory)
    {
        return factory.apply(this.reason, this.cause);
    }

}