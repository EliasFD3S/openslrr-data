package java.game;

import java.io.*;
import java.util.*;
import java.util.resource.*;
import java.game.*;
import java.render.*;	//Text
import java.render.osd.*;	//Text
import java.sound.*;
import java.render.osd.dialog.*; //Dialog Window

import java.game.parts.*;
import java.game.parts.enginepart.*;

// OpenSLRR (#765): Tsukuba Circuit's scene: its map entry (the statics the
// track selector shows), the ground, the navigator, the start places of the
// player and the opponents for each mode (RaceOption), the pit details and
// the drag finish line. Tsukuba_Circuit extends it with the race logic.
public class Tsukuba_CircuitScene extends Track
{

	final static String MapName = "Tsukuba Circuit";
	final static String MapDescription = "The Tsukuba Circuit is a motorsport race  \n track located in Shimotsuma, a neighboring  \n city of Tsukuba, Ibaraki Prefecture, Japan.  \n It is 2.045 kilometres (1.271 mi) long, has 32  \n pits and the longest straight is 437 metres  \n (0.272 mi) long. There is a small chicane  \n corner that is used for motorcycle racing  \n only and increases the total length to 2.070  \n kilometres (1.286 mi). The track was  \n established in 1966 with the aim of  \n attracting young people to participate in  \n motor sports, but was not actually  \n completed until 1970.";
	final static String MapAuthor = "Author: Driftmonkey";
	final static ResourceRef MapImage = new ResourceRef(Maps.Addon_Maps.Tsukuba_Circuit:0x0005r); // Image for track selector
	final static float	TS_Version = 1.0; // Do not change it!
    RenderRef details;
	final static int RaceOption = 0;
	Vector3	raceBot1_posStart;
	Ypr		raceBot1_oriStart;
	Vector3	raceBot2_posStart;
	Ypr		raceBot2_oriStart;
	Vector3	raceBot3_posStart;
	Ypr		raceBot3_oriStart;
	Vector3	raceBot4_posStart;
	Ypr		raceBot4_oriStart;
	//Drag stuff
    Trigger	FinishTrigger;
	public Tsukuba_CircuitScene()
	{
		//posStart = new Vector3( 0.000, 0.000, 0.000 ); // Start car position
		//oriStart = new Ypr( 0.000, 0.000, 0.000 ); // Start car rotation

		map = new GroundRef( Maps.Addon_Maps.Tsukuba_Circuit:0x00000001r );
		nav = new Navigator( -5.317-2.64, -15.996, 2.64, maps.test_track.smallmap:0x00000001r, maps.test_track.smallmap:0x00000002r, maps.test_track.smallmap:0x00000005r, 6, 8, 10 ); // GPS map
		
	    if ( RaceOption == 3 ) // Circuit Mode - Player and Opponents position
		{			
			posStart = new Vector3( -74.320, -3.832, -95.871 );
			oriStart = new Ypr(-1.588, 0.000, 0.004  );
			
			raceBot1_posStart = new Vector3( -46.511, -3.811, -89.759 ); // First opponent start position
			raceBot1_oriStart = new Ypr( -1.561, -0.009, 0.001 ); // First opponent start rotation

			raceBot2_posStart = new Vector3( -55.279, -3.813, -95.872 ); // Second opponent start position
			raceBot2_oriStart = new Ypr( -1.573, -0.000, 0.000 ); // Second opponent start rotation
			
			raceBot3_posStart = new Vector3( -63.527, -3.809, -89.700 ); // Third opponent start position
			raceBot3_oriStart = new Ypr( -1.533, -0.009, 0.001 ); // Third opponent start rotation
		}
		else //Player position for other gamemodes
		{
			posStart = new Vector3( -1.479, -3.811, -76.826 ); // Start car position
		    oriStart = new Ypr( -1.560, -0.000, -0.000 ); // Start car rotation
		}

		if ( RaceOption == 0 ) // Drag Mode Map
		{
			map = new GroundRef( Maps.Addon_Maps.Tsukuba_Circuit:0x00000001r );
			
			
			raceBot4_posStart = new Vector3( 379.173, -24.174, -1164.224 ); // Drag opponent start position
			raceBot4_oriStart = new Ypr( 2.847, -0.007, 0.000 ); // Drag opponent start rotation
		}
		else //Other modes map
		{
			map = new GroundRef( Maps.Addon_Maps.Tsukuba_Circuit:0x00000001r );
		}
		//GPS for all modes
		nav = new Navigator( -5.317-2.64, -15.996, 2.64, maps.test_track.smallmap:0x00000001r, maps.test_track.smallmap:0x00000002r, maps.test_track.smallmap:0x00000005r, 6, 8, 10 ); // GPS map
	}

	// The pit details, and the drag finish line in drag mode.
	public void createSceneObjects()
	{
		details = new RenderRef( map, Maps.Addon_Maps.Tsukuba_Circuit:0x00000169r, null );
		if ( RaceOption == 0 )
		{
			FinishTrigger = new Trigger( map, null, new Vector3( -68.213, 11.820, 555.335 ), 15, 10, 0.001, "finish" );
			addNotification( FinishTrigger.trigger, EVENT_TRIGGER_ON, EVENT_SAME, null, "event_handlerFinish" );
		}
	}

	public void destroySceneObjects()
	{
		details.destroy();
		if ( FinishTrigger )
		{
			remNotification( FinishTrigger.trigger, EVENT_TRIGGER_ON );
			FinishTrigger.finalize();
			FinishTrigger = null;
		}
	}
}
