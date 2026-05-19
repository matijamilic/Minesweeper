package minesweeper;

public class TestMatchesAnalysis {

	public static void main(String[] args) {
		
		MatchFactory factory = new MatchFactory();
		try {
			MatchDataset dataset = factory.fromCSV("matches.csv");
			
			double avgVictory = dataset.getAverageClicksByResult("VICTORY");
			double avgDefeat = dataset.getAverageClicksByResult("DEFEAT");
			MatchSummary bestMatch = dataset.getMatchWithHighestClickRate();
			System.out.println("Prosjecan broj klikova za izgubljene meceve:"+avgDefeat);
			System.out.println("Prosjecan broj klikova za pobjedjene meceve:"+avgVictory);
			System.out.println("Mec sa najboljim prosjekom klikova:"+bestMatch);
			
		}catch(Exception e) {
			System.out.println("Greska pri radu sa fajlom");
		}
	}

}
