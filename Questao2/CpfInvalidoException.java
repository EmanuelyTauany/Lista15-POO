public class CpfInvalidoException extends IllegalArgumentException {

    public CpfInvalidoException(){    
    }

    public CpfInvalidoException(String message){
        super(message);
    }
}