package com.EhospitalApp.util;

import org.springframework.stereotype.Component;

@Component
public class Filterchar {
	
	public String killchar(String inchar) {
	      if (inchar == null) {
	         return null;
	      } else {
	         String message = inchar.replace('<', '_');
	         message = message.replace('>', '_');
	         message = message.replace('"', '_');
	         message = message.replace('\'', '_');
	         message = message.replace('%', '_');
	         message = message.replace(';', '_');
	         message = message.replace('(', ' ');
	         message = message.replace(')', ' ');
	         message = message.replace('&', '_');
	         message = message.replace('+', '_');
	         message = message.replace('=', ' ');
	         return message;
	      }
	   }

}
