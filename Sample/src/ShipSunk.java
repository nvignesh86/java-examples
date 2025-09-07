import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShipSunk {

	public static void main(String[] args) {
		String S = "1A 2A,12A 12A";
		String T ="12A";
		
		List<String> hitList = Arrays.asList(T.split(" "));
		
		String shipList[] = S.split(",");
		ArrayList<ArrayList> shipLists = new ArrayList<>();
		for(int i=0;i<shipList.length;i++) {
			String ship[] = shipList[i].split(" ");
			shipLists.add(shipList(ship[0],ship[1]));
		}
			
		int sinkCount = 0;
		int hitCount =0;
		for(int i=0;i<shipLists.size();i++) {
			System.out.println(shipLists.get(i));
			ArrayList ship = shipLists.get(i);
			int beforeHitLength = ship.size();
			ship.removeAll(hitList);
			if(ship.size() == 0) {
				sinkCount++;
			}else if(beforeHitLength != ship.size()) {
				hitCount++;
			}
		}
		
		System.out.println(sinkCount +","+hitCount);
		
	}
	
	public static ArrayList shipList(String a,String b) {
		String aa[] = a.split("");
		String bb[] = b.split("");
		//System.out.println(a.substring(-1));
		//System.out.println(b.substring(0,b.length()-1));
		int r1 = Integer.parseInt(a.substring(0,a.length()-1));
		int r2 = Integer.parseInt(b.substring(0,b.length()-1));
		int col1 = aa[aa.length-1].charAt(0);
		int col2 = bb[bb.length-1].charAt(0);
		ArrayList<String> ship =new ArrayList<String>();
		for(int i=r1;i<=r2;i++ ) {
			for(int j=col1;j<=col2;j++) {
				ship.add(String.valueOf(i)+ Character.toString((char)j));
			}
		}
		return ship;
	}

}
