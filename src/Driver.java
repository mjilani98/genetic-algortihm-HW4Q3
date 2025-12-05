import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Driver {
	
	private static int numberItems;
	private static int maximumWeight;
	private static int[][] table;

	public static void main(String[] args) throws IOException
	{
		//Scanner object 
		Scanner input = new Scanner(System.in);

		//get input file
		System.out.println("Enter the name of the input file name : ");
		String inputFile = input.nextLine();
		
		//get output file 
		System.out.println("Enter the name of the output file name : ");
		String outputFile = input.nextLine();
		
		//get data from input file
		getData(inputFile);	
	
		//crate a genetic object
		Genetic genetic = new Genetic(table , numberItems,maximumWeight);
		
		//set parameters
		genetic .setParameters(10000, numberItems, 1000, 0.3, 0.2, 12943);
		
		//set output file name 
		genetic.setOutputFile(outputFile);
		
		//solve 
		genetic.solve();
		
		
	}
	
	//method gets the data from the input file 
	public static void getData(String inputFile) throws IOException
	{
		//open file
		Scanner inFile = new Scanner(new File(inputFile));
		
		
		numberItems = inFile.nextInt();		//number of items
		maximumWeight = inFile.nextInt();	//maximum weight
		
		table = new int[numberItems][3];	//initialize the array
		
		//get data from file
		for(int x = 0 ; x < numberItems ; x++)
		{
			int itemId = inFile.nextInt();		//item id
			int buyingPrice = inFile.nextInt(); //buying price
			int targetPrice = inFile.nextInt(); //target price
			
			int expectedProfit = targetPrice - buyingPrice;
			
			table[x][0] = itemId;			//store item id
			table[x][1] = buyingPrice;		//store buying price
			table[x][2] = expectedProfit;	//store expected profit
		}
		
		
		inFile.close();
	}

	
	
}
