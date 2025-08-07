package com.promad.recursoasignado.utils;

public class testDto2  implements Runnable {
    private   String mensaje;
    private   String mensaje2;
    private   String canal;
	     
	     
	     

	     public testDto2(String mensaje,String mensaje2, String canal ) {
			super();
			this.canal = canal;
			this.mensaje = mensaje;
			this.mensaje2 = mensaje2;
		}

		@Override
	     public void run() {


			System.out.println("OTRO TREAD ");
			System.out.println("CANAL :"+canal+"|||| MENSAJE1:"+mensaje+"|||| MENSAJE2:"+mensaje2);
			
			
	    	 
	     } 

}

 
