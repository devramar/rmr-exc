# Exit Codes

Exit codes are represented by the class:
* `dev.ramar.exc.ExitCodeException`

They provide a standard way for application code to request that the program terminate with a particular process exit code.


## `ExitCodeException`

`ExitCodeException` carries the process exit code through the application's normal exception flow.

It can also be thrown directly:

```java
throw new ExitCodeException(2, "Invalid argument.");
```

An `ExitCodeException` may also wrap another exception:

```java
throw new ExitCodeException(1, "Failed to load configuration.", ex);
```

## Expected application behaviour

An uncaught `ExitCodeException` indicates that the application intends to terminate.

The top-level runner should:

1. Print the exception's message to `stderr` when one is present. if an inner exception is provided, showing the stack trace is ideal.
2. Terminate the application using the exception's `.code()` value as the process exit code.

Application code should therefore throw `ExitCodeException` rather than calling `System.exit()` directly.


## Typical Usage

For a standard application with certain areas of error codes, a utility class like this is typically constructed.
```java
public class ExitCodes
{

    /* returns range 100-199 */
    public static class UserSanitisation
    {
        public static ExitCodeException Generic(String message)
        {
            return new ExitCodeException(199, message);
        }

        public static ExitCodeException ArgumentNotProvided(String argumentName)
        {
            return new ExitCodeException(101, "argument '%s' not provided.".formatted(argumentName));
        }
    }
    /* returns range 200-299 */
    public static class AnotherRange
    {
        /// generic error in a range always returns the highest number
        public static ExitCodeException Generic(String message)
        {
            return new ExitCodeException(299, message);
        }
    }
}
```

for smaller apps, `ExitCodes` itself has direct static methods to return errors.