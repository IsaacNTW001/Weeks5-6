public class Coordinate{

	private double latitude;
	private double longitude;


	public Coordinate(double lat, double lon){
		if(lat > 90 || lat < -90){
			throw new IllegalArgumentException("Latitude range is [-90, 90], but found " + lat);
		}
		if(lon > 180 || lon < -180){
			throw new IllegalArgumentException("Latitude range is [-180, 180], but found " + lon);	
		}

		latitude = lat;
		longitude = lon;
	}

	public double getLatitude(){return latitude;}
	public double getLongitude(){return longitude;}


	public String toString(){
		// Implement a toString method
		return this.longitude+" , "+this.latitude;
	}

	private int sign(double deg){
		// Your code here
		// Determine if the coordinate is positive or negative
		// Send a 1 or a -1 for positive or negative, respectively

		if(deg<0){
			return -1;
		}
		else if(deg>0){
			return 1;
		}

		return 0;
	}
	private String sexagecimalDegrees(double deg){

		double absoluteDegrees = Math.abs(deg);
		double floorAbsoluteDegrees = Math.floor(absoluteDegrees);
		int degrees = (int) (sign(deg)*floorAbsoluteDegrees);
		int minutes = (int)(60*(absoluteDegrees-floorAbsoluteDegrees));
		int seconds = (int)( 3600*(absoluteDegrees-floorAbsoluteDegrees) - 60*minutes);

		return degrees+" ° "+minutes +" ' "+ seconds +" '' ";

	}

	public String toSexagecimal(){
		String sexagecimalLat = sexagecimalDegrees(latitude);
		String sexagecimalLon = sexagecimalDegrees(longitude);

		//System.out.print(sexagecimalLat+"  Lat Lon"+sexagecimalLon);
		String ns = "N";
		String ew = "W";

		if(latitude<0){
			ns="S";
		}
		if(longitude>0){
			ew = "E";
		}
		// Your code here
		// Use the methods above to create the appropriate string to return

		return ""+sexagecimalLat + ns + ", " + sexagecimalLon + ew;
	}
	

	private double haversine(double angle){
		// Modify this method to calculate the haversine
		// for the angle between latitudes or longitudes
		//Jag hittade detta i hos wikipedias haversine formel som säger 	 hav täta =  sin^2(täta/2), där täta är vinklen.
		return Math.pow(Math.sin(angle/2),2);
	}

	public double distanceTo(Coordinate that){
		// You can use the following reference to find pointers on how to implement the Haversine formula 
		// https://community.esri.com/t5/coordinate-reference-systems-blog/distance-on-a-sphere-the-haversine-formula/ba-p/902128
		// You can even use this reference: https://www.baeldung.com/java-find-distance-between-points
		// But bear in mind that YOU MUST NOT CHANGE THE SIGNATURE FOR THIS METHOD
		// And that you need to use the haversine() method above as well
		// You are only allowed to use the Math library and nothing else

		//double latitudeOne = 
		//double latitudeTwo =;

		double longitudeOne = this.latitude;
		double longitudeTwo = that.latitude;

		double distanceLatitude = Math.toRadians(this.latitude -that.latitude);
		double distanceLongitude = Math.toRadians(this.longitude - that.longitude);


		double startLatitude = Math.toRadians(this.latitude);
		double endLatitude = Math.toRadians( that.latitude);



		double theta = haversine(distanceLatitude)+ Math.cos(startLatitude)*Math.cos(endLatitude)*haversine(distanceLongitude);
		double earthRadius = 6371.01; //in Km

		double c = 2*Math.asin(Math.sqrt(theta)); // Modify this according to the formulas you read

		// Your code here
		
		return c*earthRadius;
	}

	// Create a simple test program
	public static void main(String[] args){
		Coordinate c1 = new Coordinate(56.6744, 12.8578);
		Coordinate c2 = new Coordinate(56.0465, 12.6945);


		System.out.println("Halmstad is at " + c1.toString() + " or " + c1.toSexagecimal());
		System.out.println("Helsingborg is at " + c2.toString() + " or " + c2.toSexagecimal());
		System.out.println("The distance between them is " + c1.distanceTo(c2) + " km");
		


	}
}