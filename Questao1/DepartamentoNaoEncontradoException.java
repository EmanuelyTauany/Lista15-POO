public class DepartamentoNaoEncontradoException extends IllegalArgumentException{
    
    public DepartamentoNaoEncontradoException(){    
    }

    public DepartamentoNaoEncontradoException(String message){
      super(message);
    }
}