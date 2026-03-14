package kom.klef.fsad.skill9.exception;

public class InvalidInputException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message)
    {
        super(message);
    }
}