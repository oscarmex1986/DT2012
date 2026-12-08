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
		return latitude + ", " + longitude;
	}

	private int sign(double deg){
		// Your code here
		// Determine if the coordinate is positive or negative
		// Send a 1 or a -1 for positive or negative, respectively
		int sign = 1;
		if(deg < 0) sign = -1;
		return sign;
	}
	private String sexagecimalDegrees(double deg){
		// Follow the process for conversion from the Wikipedia page
		// https://en.wikipedia.org/wiki/Geographic_coordinate_conversion
		// and determine the values for the variables degrees, minutes, and seconds
		double absDegrees = Math.abs(deg);
		int floorAbsDegrees = (int)absDegrees;
		int degrees = sign(deg) * floorAbsDegrees;
		int minutes = (int)(60 * (absDegrees - floorAbsDegrees));
		double seconds = 3600 * (absDegrees - floorAbsDegrees) - 60 * minutes;
		String r = degrees + "º " + minutes + "' " + seconds + "''";
		return r;

	}

	public String toSexagecimal(){
		String ns = "N";
		String ew = "E";
		if(latitude < 0) ns = "S";
		if(longitude < 0) ew = "W";
		return sexagecimalDegrees(latitude) + " " + ns + ", " + sexagecimalDegrees(longitude) + " " + ew;
	}
	

	private double haversine(double angle){
		// Modify this method to calculate the haversine
		// for the angle between latitudes or longitudes
		
		return Math.pow(Math.sin(angle / 2), 2);
	}

	public double distanceTo(Coordinate that){
		// You can use the following reference to find pointers on how to implement the Haversine formula 
		// https://community.esri.com/t5/coordinate-reference-systems-blog/distance-on-a-sphere-the-haversine-formula/ba-p/902128
		// You can even use this reference: https://www.baeldung.com/java-find-distance-between-points
		// But bear in mind that YOU MUST NOT CHANGE THE SIGNATURE FOR THIS METHOD
		// And that you need to use the haversine() method above as well
		// You are only allowed to use the Math library and nothing else
		double c = 0.0; // Modify this according to the formulas you read
		double earthRadius = 6371.01; //in Km

		double startLat = this.latitude;
		double startLong = this.longitude;
		double endLat = that.latitude;
		double endLong = that.longitude;

		double dLat = Math.toRadians((endLat - startLat));
	    double dLong = Math.toRadians((endLong - startLong));

	    startLat = Math.toRadians(startLat);
	    endLat = Math.toRadians(endLat);

	    double a = haversine(dLat) + Math.cos(startLat) * Math.cos(endLat) * haversine(dLong);
	    c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

		return c * earthRadius;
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
