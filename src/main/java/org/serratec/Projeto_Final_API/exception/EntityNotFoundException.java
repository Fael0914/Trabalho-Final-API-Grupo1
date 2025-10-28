package org.serratec.Projeto_Final_API.exception;

public class EntityNotFoundException extends RuntimeException {
    
		private static final long serialVersionUID = 1L;

		public EntityNotFoundException(String message) {
         super(message);
     }
}


