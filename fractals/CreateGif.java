package fractals;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.imageio.stream.FileImageOutputStream;
import javax.imageio.stream.ImageOutputStream;


public class CreateGif {
	public static void makeGif(String[] s, int t) throws Exception {
		if (s.length > 1) {
		    // grab the output image type from the first image in the sequence
		    BufferedImage firstImage = ImageIO.read(new File(s[0]));

		    // create a new BufferedOutputStream with the last argument
		    ImageOutputStream output = 
		      new FileImageOutputStream(new File(s[s.length - 1]));

		    // create a gif sequence with the type of the first image, 1 second
		    // between frames, which loops continuously
		    GifSequenceWriter writer = 
		      new GifSequenceWriter(output, firstImage.getType(), t, false);

		    // write out the first image to our sequence...
		    writer.writeToSequence(firstImage);
		    for(int i=1; i<s.length-1; i++) {
		      BufferedImage nextImage = ImageIO.read(new File(s[i]));
		      writer.writeToSequence(nextImage);
		    }

		    writer.close();
		    output.close();
		  } else {
		    System.out.println(
		      "Usage: java GifSequenceWriter [list of gif files] [output file]");
		  }
		}
	
	 
}
