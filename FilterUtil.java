import java.io.*;
import java.util.*;

public class FilterUtil {
    public static void main( String[] args ) {      //
        String outputPath = ".";
        String prefix = "";
        boolean append = false;
        boolean shortStats = false;
        boolean fullStats = false;

        List<String> inputFiles = new ArrayList<>();    

        for ( int i = 0; i < args.length; i++ ) {     
            if ( args[i].equals("-o") ) {
                if ( i + 1 < args.length ) {
                    outputPath = args[i + 1];   
                    i++;
                } else {
                    System.out.println( "Ошибка: -o требует путь" );
                    return;
                }   
            } else if ( args[i].equals("-p" ) ) {
                if ( i + 1 < args.length ) {
                    prefix = args[i + 1];
                    i++;    
                } else {
                    System.out.println( "Ошибка: -p требует префикс" );
                    return;
                }   
            } else if ( args[i].equals( "-a" ) ) {
                append = true;
            } else if ( args[i].equals( "-s" ) ) {
                shortStats = true;
            } else if ( args[i].equals( "-f" ) ) {  
                fullStats = true;
            } else {
                inputFiles.add( args[i] );
            }
        }

        if ( inputFiles.isEmpty() ) {
            System.out.println( "Ошибка: укажи хотя бы один файл" );
            return;             //
        }

        String intFile = outputPath + "/" + prefix + "integers.txt";
        String floatFile = outputPath + "/" + prefix + "floats.txt";
        String stringFile = outputPath + "/" + prefix + "strings.txt";
        
        List<Integer> ints = new ArrayList<>();
        List<Double> floats = new ArrayList<>();
        List<String> strings = new ArrayList<>();

        for ( String file : inputFiles ) {
            try {
                Scanner scanner = new Scanner( new File( file ) );
                while ( scanner.hasNextLine() ) {
                    String line = scanner.nextLine().trim();
                    if ( line.isEmpty() ) continue;

                    try {
                        int num = Integer.parseInt( line );
                        ints.add(num);
                    } catch ( NumberFormatException e1 ) {
                        try {
                            double num = Double.parseDouble( line );
                            floats.add( num );
                        } catch ( NumberFormatException e2 ) {
                            strings.add( line );
                        }
                    }
                }
                scanner.close();
            } catch ( FileNotFoundException e ) {
                System.out.println( "Ошибка: файл " +file+ " не найден" );
            }
        }

        if ( !ints.isEmpty() ) {    
            try {           
                FileWriter writer = new FileWriter( intFile, append );
                for ( int num : ints ) {
                    writer.write( num + "\n" );
                }
                writer.close();
            } catch ( IOException e ) {
                System.out.println( "Ошибка записи в " + intFile + ": " + e.getMessage() );   
            }
        }

        if ( !floats.isEmpty() ) { 
            try {
                FileWriter writer = new FileWriter( floatFile, append ); 
                for ( double num : floats ) { 
                    writer.write( num + "\n" ); 
                }
                writer.close(); 
            } catch ( IOException e ) {     
                System.out.println( "Ошибка записи в " + floatFile + ": " + e.getMessage() );
            }
        }   

        if ( !strings.isEmpty() ) {
            try {
                FileWriter writer = new FileWriter( stringFile, append );
                for ( String str : strings ) {
                    writer.write( str + "\n" );   
                }
                writer.close();
            } catch ( IOException e ) { 
                System.out.println( "Oшибка записи в " + stringFile + ": " + e.getMessage() );
            }
        }

        //

        if ( shortStats || fullStats ) {        //statistic
            if ( !ints.isEmpty() ) {
                System.out.println( "Integers: count=" + ints.size() ); 
                if ( fullStats ) {
                    int min = Collections.min( ints );
                    int max = Collections.max( ints );  
                    long sum = 0;
                    for ( int num : ints ) sum += num;  
                    double avg = ( double ) sum / ints.size();
                    System.out.println( " min=" + min + ", max=" + max + ", sum=" + sum + ", avg=" + avg );     
                }
            }

            if ( !floats.isEmpty() ) {
                System.out.println( "Floats: count=" + floats.size() ); 
                if ( fullStats ) {
                    double min = Collections.min( floats ); 
                    double max = Collections.max( floats );
                    double sum = 0; 
                    for ( double num : floats ) sum += num;
                    double avg = sum / floats.size();   
                    System.out.println( " min=" + min + ", max=" + max + ", sum=" + sum + ", avg=" + avg ); 
                }
            }

            if ( !strings.isEmpty() ) {         
                System.out.println( "Strings: count=" + strings.size() );   
                if ( fullStats ) {
                    int minLen = Integer.MAX_VALUE; 
                    int maxLen = 0;
                    for ( String str : strings ) {  
                        int len = str.length(); 
                        if ( len < minLen ) minLen = len;
                        if ( len > maxLen ) maxLen = len;
                    }       
                    System.out.println( " min length=" +minLen+ ", max length=" +maxLen );      
                }
            }   
        }
    }
}
