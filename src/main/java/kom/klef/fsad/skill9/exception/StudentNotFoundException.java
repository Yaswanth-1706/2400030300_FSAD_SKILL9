package kom.klef.fsad.skill9.exception;

public class StudentNotFoundException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    public StudentNotFoundException(String message)
    {
        super(message);
    }
}