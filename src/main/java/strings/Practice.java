package strings;

import java.io.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Practice {
	

	public static void main(String[] args) throws IOException {
		
	
		String str="younis";
		
	   char ch[]= str.toCharArray();
	   
	   
	   for(int i=0;i<3;i++)
	   {
		   char first=ch[0];

		   for(int j=0;j<ch.length-1;j++)
		   {
			  ch[j]=ch[j+1];
		   }
			  ch[ch.length-1]=first;
	   }
	   
	   System.out.println(String.copyValueOf(ch));
	   
	   
		
		
		
		
	}
	
	}
