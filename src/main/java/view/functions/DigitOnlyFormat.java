package view.functions;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class DigitOnlyFormat extends KeyAdapter {

	public void keyTyped(KeyEvent e) {
		
		int i=0;	
			 char c = e.getKeyChar();
		      if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
		         e.consume();  // ignore event
		      }
		      
		      if(e.getKeyChar()=='.') {
		    	  if(i==1) {
		    		  e.consume();
		    	  }
		    	  else {
		    	  i=1;
		    	  }
		    }
		     
		}
		
		
	
	
}
