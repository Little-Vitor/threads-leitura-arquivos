package Thread;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class Thread1 implements Runnable{
	
	private static File file;
	private static String conteudo;
	
	public static void main(String[] args) {
		
        String diretorio = args.length > 0 ? args[0] : "arquivos";
        File file = new File(diretorio);

        String[] listaArquivos = file.list();
        if (listaArquivos == null) {
            System.out.println("Diretorio nao encontrado: " + file.getAbsolutePath());
            return;
        }

        for(String arq : listaArquivos){
        	
            if(arq.endsWith(".txt"))
            {
                System.out.println("------> " + arq + " <------");
                
                try
                {
                	new Thread(
                			new Runnable() {
                				
            					public void run() {
            						try {
            							
            							conteudo = leitura(diretorio + "\\" + arq).toString();
										
									} catch (Exception e) {			
										e.printStackTrace();
									}
            						
            					}
            				}).start();                   
                }
                catch(Exception ex){}
            }
            
        }        
    }
    
    public static String leitura(String dir) throws Exception { 
    	
    	
    	StringBuilder result = new StringBuilder();
		file = new File(dir);
		
		try (FileInputStream arq = new FileInputStream(file)) {
			int caracterLido = arq.read();
			
			while (caracterLido != -1) {
				result.append((char) caracterLido);
				caracterLido = arq.read();
			}
			
			return result.toString();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return "";
    } 
    
  
    
}
