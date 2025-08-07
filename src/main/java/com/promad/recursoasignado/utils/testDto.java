package com.promad.recursoasignado.utils;

public class testDto  implements Runnable {
    private volatile String value;
    private volatile String value2;

	     @Override
	     public void run() {
	    	 
	    	 try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	/* for(int x=0; x<100000000;x++) {
	    		 
	    		 
	    	 }*/
	    	 

		        value = "mensaje";
		        value2 = "mensaje2";
	     }

	     public String getValue() {
	         return value;
	     }
	     public String getValue2() {
	         return value2;
	     }
	 

}

 
