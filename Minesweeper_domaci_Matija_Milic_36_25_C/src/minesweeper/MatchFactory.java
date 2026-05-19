package minesweeper;

import java.io.BufferedReader;
import java.io.FileReader;


public class MatchFactory {

	public MatchDataset fromCSV(String path) throws Exception {
		
		BufferedReader reader = new	BufferedReader(
										new FileReader(path));
		MatchDataset dataset = new MatchDataset();
		
		String line = reader.readLine();
		while((line = reader.readLine())!=null) {
			MatchSummary match = parseMatch(line);
			
			dataset.addMatch(match);
		}
		reader.close();
		
		return dataset;
		
	}

	private MatchSummary parseMatch(String line) {
		
		String[] words = line.split(",");
		int matchId = Integer.parseInt(words[0]);
		String botType = words[1];
		String result = words[2];
		long timeMs = Long.parseLong(words[3]);
		int totalClicks = Integer.parseInt(words[4]);
		
		return new MatchSummary(
				matchId,
				botType,
				result,
				timeMs,
				totalClicks
			);
			
		
		
	}
	
}
