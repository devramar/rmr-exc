package dev.ramar.exc;



public final class ExceptionSummary
{
    public static String Format(Throwable ex)
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Error Trace:\n");

        Append(sb, ex, 1);

        return sb.toString();
    }

    private static void Append(StringBuilder sb, Throwable ex, int depth)
    {
        if(ex == null) return;

        String indent = "  ".repeat(depth);

        StackTraceElement[] trace = ex.getStackTrace();
        String location = trace.length > 0
            ? trace[0].getClassName() + ":" + trace[0].getLineNumber()
            : "unknown";

        sb.append(indent)
          .append(ex.getClass().getSimpleName())
          .append(": ")
          .append(ex.getMessage())
          .append(" (")
          .append(location)
          .append(")\n");

        if(ex.getCause() != null)
        {
            Append(sb, ex.getCause(), depth);
        }
    }
}