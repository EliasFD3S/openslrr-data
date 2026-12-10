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

// OpenSLRR (#765): Tsukuba Circuit's logic: the mode dialog (StartMap), the
// opponents, the lap timer and the countdown. The place is
// Tsukuba_CircuitScene.
public class Tsukuba_Circuit extends Tsukuba_CircuitScene
{
	public Tsukuba_Circuit()
	{
	}
	

	
	
	//bot stuff
	int		defaultCar = cars.racers.Baiern:0x0006r; // Default car for opponents if no custom cars found
	
	Bot		raceBot1,raceBot;
	
	Bot		raceBot2;
	
	Bot		raceBot3;
	
	Bot		raceBot4; //DragCar
	
	Marker	mRaceBot;
	
	//Timer stuff
	Text 		current_time_text, laps_text, last_time_text, best_time_text, check_text;
	Round		LoopRound;
	int			Checked, Laps;
	int			TestStatus;// -1 Ready, 0 Off, 1 Loop
	float		StartTime, LastCheckTime, BestTime = 9999;
	
	//Countdown stuff
	int			raceCountDown;
	int			checkStart;
	
	
	float botTime;
	float playerTime;
	float startTime;
	
	Round	round;
	
	Text	messageTextA;
	Text	messageTextB;
	Text	messageText0;
	Text	messageText1;
	Text	messageText2;
	Text	messageText3;

	int		testStatus = 0;
	int		triggerIndex = 0;
	int		activator = 0;
	float	testStartTime = 0.0f;
	int		raced = 0;
	int		finished = 0;

	Round	actRound = null; 
	


	public void enter( GameState prev_state )
	{
		Frontend.loadingScreen.show();
		GfxEngine.flush();
				
		createSceneObjects();
				
		/*if ( RaceOption == 0 ) // Drag Mode
		{	
			round = new Round( this, null, null );
			round.startdir( 0.0 );
			round.point( 374.041, -24.184, -1164.224, 0.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			round.point( -68.213, 11.820, 555.335, 1, 20 );	//end of big straight of nordschleife
			raceCountDown=3;			
			// Create bot and his car
			
			//----Drag Opponent
			raceBot4 = new Bot( Math.random()*59, 3, 1, 2.0, 2.0, 20.0);
		
			if ( File.exists(GameLogic.carSaveDir + "DragCar") )
				raceBot4.createCar( map, GameLogic.carSaveDir + "DragCar" );
			else
				raceBot4.createCar( map, new Vehicle( map, defaultCar, 1.0, 1.0, 1.0, 1.0, 1.0 ) );
			
			raceBot4.brain.queueEvent( null, EVENT_COMMAND, "AI_params 200.0 200.0" );
			raceBot4.car.queueEvent( null, EVENT_COMMAND, "reset" );
			raceBot4.car.queueEvent( null, EVENT_COMMAND, "reload" );
			raceBot4.car.setMatrix( raceBot4_posStart, raceBot4_oriStart );
			raceBot4.car.setParent( map );
			raceBot4.car.wakeUp();
			raceBot4.car.queueEvent( null, EVENT_COMMAND, "idle" );
			raceBot4.car.queueEvent( null, EVENT_COMMAND, "stop" );
			if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR1, raceBot4.car );
		}*/			
		if ( RaceOption == 2 ) // Time Attack Mode - Lap sectors
		{
			LoopRound = new Round( this, null, null );
			LoopRound.startdir( -0.00 );
			LoopRound.point( -34.991, -3.811, -92.052, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );	// Start/Finish			
			LoopRound.point( 46.397, -1.968, 55.045, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			LoopRound.point( 99.708, -1.488, 191.378, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			//LoopRound.point( -391.258,  -8.378, 192.276, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			
		}	
  
        if ( RaceOption == 3 ) // Circuit Mode - Lap sectors and countdown
		{
			//track stuff
			LoopRound = new Round( this, null, null );
			LoopRound.startdir( -0.00 );
			LoopRound.point( -34.991, -3.811, -92.052, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );	// Start/Finish			
			LoopRound.point( 46.397, -1.968, 55.045, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			LoopRound.point( 99.708, -1.488, 191.378, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			//LoopRound.point( -391.258,  -8.378, 192.276, 12.0, frontend:0x0060r, frontend:0x0070r, new Pori(new Vector3(0.0, 2.0, 0.0), new Ypr(0.0, 0.0, 0.0)) );
			raceCountDown=10;
			
			// Create bots and their cars
			
			//----Opponent 1
			VehicleDescriptor vdds = GameLogic.getVehicleDescriptor( VehicleType.VS_RRACE );
			raceBot1 = new Bot( Math.random()*59, 3, 1, 2.0, 2.0, 20.0);
		
			if ( File.exists(GameLogic.carSaveDir + "TC1") )
				raceBot1.createCar( map, GameLogic.carSaveDir + "TC1" );
			else
				raceBot1.createCar( map, new Vehicle( raceBot1, vdds.id, 1.0, 1.0, 1.0, 1.0, 1.0 ) );
			
			raceBot1.brain.queueEvent( null, EVENT_COMMAND, "AI_params 10.0 200.0" );
			raceBot1.car.queueEvent( null, EVENT_COMMAND, "reset" );
			raceBot1.car.queueEvent( null, EVENT_COMMAND, "reload" );
			raceBot1.car.setMatrix( raceBot1_posStart, raceBot1_oriStart );
			raceBot1.car.setParent( map );
			raceBot1.car.wakeUp();
			raceBot1.car.queueEvent( null, EVENT_COMMAND, "idle" );
			raceBot1.car.queueEvent( null, EVENT_COMMAND, "stop" );
			if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR1, raceBot1.car );
			
			//----Opponent 2
			VehicleDescriptor vddd = GameLogic.getVehicleDescriptor( VehicleType.VS_RRACE );
			raceBot2 = new Bot( Math.random()*59, 3, 1, 2.0, 2.0, 20.0);
		
			if ( File.exists(GameLogic.carSaveDir + "TC2") )
				raceBot2.createCar( map, GameLogic.carSaveDir + "TC2" );
			else
				raceBot2.createCar( map, new Vehicle( raceBot2, vddd.id, 1.0, 1.0, 1.0, 1.0, 1.0 ) );
			
			raceBot2.brain.queueEvent( null, EVENT_COMMAND, "AI_params 7.0 200.0" );
			raceBot2.car.queueEvent( null, EVENT_COMMAND, "reset" );
			raceBot2.car.queueEvent( null, EVENT_COMMAND, "reload" );
			raceBot2.car.setMatrix( raceBot2_posStart, raceBot2_oriStart );
			raceBot2.car.setParent( map );
			raceBot2.car.wakeUp();
			raceBot2.car.queueEvent( null, EVENT_COMMAND, "idle" );
			raceBot2.car.queueEvent( null, EVENT_COMMAND, "stop" );
			if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR1, raceBot2.car );
			
			//----Opponent 3
			VehicleDescriptor vdtd = GameLogic.getVehicleDescriptor( VehicleType.VS_RRACE );
			raceBot3 = new Bot( Math.random()*59, 3, 1, 2.0, 2.0, 20.0);
		
			if ( File.exists(GameLogic.carSaveDir + "TC3") )
				raceBot3.createCar( map, GameLogic.carSaveDir + "TC3" );
			else
				raceBot3.createCar( map, new Vehicle( raceBot3, vdtd.id, 1.0, 1.0, 1.0, 1.0, 1.0 ) );
			
			raceBot3.brain.queueEvent( null, EVENT_COMMAND, "AI_params 8.0 200.0" );
			raceBot3.car.queueEvent( null, EVENT_COMMAND, "reset" );
			raceBot3.car.queueEvent( null, EVENT_COMMAND, "reload" );
			raceBot3.car.setMatrix( raceBot3_posStart, raceBot3_oriStart );
			raceBot3.car.setParent( map );
			raceBot3.car.wakeUp();
			raceBot3.car.queueEvent( null, EVENT_COMMAND, "idle" );
			raceBot3.car.queueEvent( null, EVENT_COMMAND, "stop" );
			if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR1, raceBot3.car );
			//Bot end
		} 
		
		super.enter( prev_state );
                      

		best_time_text = osd.createText( "" , Frontend.largeFont, Text.ALIGN_LEFT, -0.9, -0.9 );
		last_time_text = osd.createText( "" , Frontend.largeFont, Text.ALIGN_LEFT, -0.9, -0.82 );
		current_time_text = osd.createText( "", Frontend.largeFont, Text.ALIGN_LEFT, -0.9, -0.74 );

		check_text = osd.createText( "", Frontend.largeFont, Text.ALIGN_RIGHT, 0.9, -0.9 );
		laps_text = osd.createText( "" , Frontend.largeFont, Text.ALIGN_RIGHT, 0.9, -0.82 );
		
		messageTextA = osd.createText( "", Frontend.largeFont, Text.ALIGN_CENTER, 0.0, -0.8 );
		messageTextB = osd.createText( "", Frontend.largeFont, Text.ALIGN_CENTER, 0.0, -0.7 );
		messageText0 = osd.createText( "", Frontend.largeFont, Text.ALIGN_RIGHT, 0.0, -0.7 );
		messageText1 = osd.createText( "", Frontend.largeFont, Text.ALIGN_LEFT, 0.0, -0.7 );
		messageText2 = osd.createText( "", Frontend.largeFont, Text.ALIGN_CENTER, 0.0, -0.6 );
		messageText3 = osd.createText( "", Frontend.largeFont, Text.ALIGN_CENTER, 0.0, -0.3 );
		
		player.car.wakeUp();
		player.car.command( "idle" );// Run car engine

	}

	public void exit( GameState next_state )
	{
		if ( RaceOption == 2 )
		{
			if( !(next_state instanceof RaceSetup) )
				removeAllTimers();

				LoopRound.destroy();
				LoopRound = null;

			if( nav && mRaceBot )
			{
				nav.remMarker( mRaceBot );	
				mRaceBot=null;
			}			
		}
		if ( RaceOption == 3 )
		{
			if( !(next_state instanceof RaceSetup) )
				removeAllTimers();

				LoopRound.destroy();
				LoopRound = null;

			if( nav && mRaceBot )
			{
				nav.remMarker( mRaceBot );	
				mRaceBot=null;
			}			
		}
		/*if ( RaceOption == 0 )
		{
			if( !(next_state instanceof RaceSetup) )
			removeAllTimers();

			round.destroy();
			round = null;

			if( nav && mRaceBot )
			{
				nav.remMarker( mRaceBot );	
				mRaceBot=null;
			}
		}*/

		destroySceneObjects();
				
		super.exit( next_state );
	}
	
	public void LoopTest_Start()
	{
		StartTime = System.simTime();
		
		Checked = 0;
		TestStatus = 1;
		
		if(BestTime == 9999) best_time_text.changeText( "Best Time: N/A" );
		else best_time_text.changeText( "Best Time: " + String.timeToString( BestTime, String.TCF_NOHOURS ) );

		//check_text.changeText( "Sectors: 0/"+LoopRound.positions.size() );
		if ( RaceOption == 3 )
		{
			laps_text.changeText("Laps: " + Laps +"/3");
		}
		else
		{
			laps_text.changeText("Laps: " + Laps);
		}	
	}
	
	public void event_handlerTrigger( GameRef obj_ref, int event, String param )
	{
		int	id = param.token(0).intValue();

		if ( RaceOption == 0 )
		{
			if (id == player.car.id())
			{
				if( event == EVENT_TRIGGER_ON )
				{
					if( !activeTrigger )
					{
						activeTrigger=obj_ref.id();
						activator = id;
					}
				}
				else
				{
					activeTrigger=0;
				}
			}	
		}
		else
		if( id == player.car.id() )
		{
			if( event == EVENT_TRIGGER_ON )
			{
				int	trgId = obj_ref.id();
				activeTrigger = trgId;
				LastCheckTime = System.simTime();

				if( id == player.car.id() )
				{
					if( LoopRound.trigger.elementAt( 0 ).trigger.id() == trgId )
					{// Start/Finish
						if( TestStatus == 1 )// Loop
						{
							if( Checked == LoopRound.positions.size()-1 )// Finished
							{
								last_time_text.changeText( "Last Time: " + String.timeToString( System.simTime()-StartTime, String.TCF_NOHOURS ) );
								
								Laps += 1;
								laps_text.changeText("Laps: " + Laps);

								if(System.simTime()-StartTime < BestTime)
								{
									BestTime = System.simTime()-StartTime;
									best_time_text.changeText( "Best Time: " + String.timeToString( BestTime, String.TCF_NOHOURS ) );
									setMessage( "New Record: " +  String.timeToString( BestTime, String.TCF_NOHOURS ) );
								}
								else
									setMessage( "Lap Time: " + String.timeToString((System.simTime()-StartTime), String.TCF_NOHOURS ));
							}
							else
								setMessage( "Sector missed! Try again" );

							LoopTest_Start();
						}
					}
					else
					{// everyone checkpoint

						if( TestStatus == 1 && LoopRound.trigger.elementAt( Checked+1 ).trigger.id() == trgId )// Circuit
						{
							Checked++;
							//setMessage( "Sector "+Checked+" of "+LoopRound.positions.size()+" passed!" );
							setMessage( "Sector "+Checked+" Time: " + String.timeToString((System.simTime()-StartTime), String.TCF_NOHOURS ));							
							//check_text.changeText( "Sectors: "+Checked+"/"+LoopRound.positions.size() );
						}
					}
				}
			}
			else
			{
				activeTrigger = 0;
			}
		}
	}
	
	public void handleEvent( GameRef obj_ref, int event, int param )
	{
		super.handleEvent( obj_ref, event, param );		
		
		if ( RaceOption == 3 ) // Circuit Mode timer trigger
		{
			if( activeTrigger && activeTrigger == LoopRound.trigger.elementAt(0).trigger.id() )// Loop start/finish trigger
			{
				if( TestStatus == 0 && player.car.getSpeedSquare() > 0.1 )
				{
						TestStatus = -1;
				}	
				if( TestStatus == -1 )// start timers
				{
						checkStart = -1;//erase GO! message
						last_time_text.changeText( "Last Time: N/A" );
						LastCheckTime = System.simTime();
						LoopTest_Start();
				}
			}	
			checkStart = 1;// start counter		
			if( param == 2 )	//one sec tick
			{
				if( checkStart == 1 &&  TestStatus == 0 )	
				{
					if( raceCountDown )	//3..2..1..
					{
						if( raceCountDown == 10 )
						{								
								setMessage( "10" );
								player.car.queueEvent( null, GameType.EVENT_COMMAND, "stop" );
								raceBot1.brain.command( "AI_BeginRace 0.5" );
								raceBot2.brain.command( "AI_BeginRace 0.5" );
								raceBot3.brain.command( "AI_BeginRace 0.5" );								
						}
						else 
						if( raceCountDown == 2 )
						{								
								setMessage( "2" );							
						}
						else 
						if( raceCountDown == 1 )
						{							
								setMessage( "1" );
								raceBot1.brain.command( "AI_BeginRace 1.0" );
								raceBot2.brain.command( "AI_BeginRace 1.0" );
								raceBot3.brain.command( "AI_BeginRace 1.0" );
						}
						setMessage( raceCountDown-- );		
					}	
					else
					{							
							setMessage( "GO!" );
							
							player.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
								
							//----Wake up A.I-bots
							if (raceBot1)
							if (raceBot1.car)
								raceBot1.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
							if( raceBot1 )
								raceBot1.followSplineTrack( 0.01, "maps\\Addon_Maps\\Tsukuba_Circuit\\Raceline.spl", player.car.id() ); // Opponent 1 starts racing using the .spl
									
							if (raceBot2)
							if (raceBot2.car)
								raceBot2.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
							if( raceBot2 )
								raceBot2.followSplineTrack( 0.01, "maps\\Addon_Maps\\Tsukuba_Circuit\\Raceline2.spl", player.car.id() ); // Opponent 2 starts racing using the .spl	
									
							if (raceBot3)
							if (raceBot3.car)
								raceBot3.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
							if( raceBot3 )
								raceBot3.followSplineTrack( 0.01, "maps\\Addon_Maps\\Tsukuba_Circuit\\Raceline3.spl", player.car.id() ); // Opponent 3 starts racing using the .spl										
					}
				}
			}		
		}
		/*if ( RaceOption == 0 ) //Drag mode time trigger
		{
			if( actRound )
			{
				if( testStatus == 0 && raced == 0)
				{
					messageTextA.changeText( actRound.messageA );
					messageTextB.changeText( actRound.messageB );
					messageText0.changeText( "" );
					messageText1.changeText( "" );
					messageText2.changeText( "" );
					messageText3.changeText( "" );
					testStatus = 1;
				}
				if( testStatus == 1 )
				{
					messageTextA.changeText( "" );
					messageTextB.changeText( "" );
					messageText0.changeText( "Time: " );
					testStartTime = System.simTime();
				}
				if( testStatus == 2 )
				{
					float	time = System.simTime() - testStartTime;
					messageText1.changeText( String.timeToString( time, String.TCF_NOHOURS ) + " s" );
				}
			}
			if( event == EVENT_TIME )
			{
				if( activeTrigger )
				{
					if( player.car.getSpeedSquare() < 0.01 )	//slow speed?
					{	
						checkStart = 1;
						if( round )
						{
							if( activeTrigger == round.trigger.elementAt(0).trigger.id() )
							{
								Ypr ypr = player.car.getOri();
								float diff = ypr.y-round.startOri.y;
								if( diff >= 3.14 )
									diff = 6.28 - diff;
								if( diff <= -3.14 )
									diff = -6.28 - diff;
									
								if( diff < 0.5f && diff > -0.5f)
								{
									actRound = round;
									testStatus = 0;
									triggerIndex = 1;
								}									
								if( param == 2 )	//one sec tick
								{
									if( checkStart == 1 )
									{
										if( raceCountDown )	//3..2..1..
										{
											if( raceCountDown == 3 )
											{								
												setMessage( "3" );
												player.car.queueEvent( null, GameType.EVENT_COMMAND, "stop" );
												raceBot4.brain.command( "AI_BeginRace 0.5" );
											}
											else 
											if( raceCountDown == 2 )
											{								
												setMessage( "2" );							
											}
											else 
											if( raceCountDown == 1 )
											{							
												setMessage( "1" );
												raceBot4.brain.command( "AI_BeginRace 1.0" );
											}			
											setMessage( raceCountDown-- );		
										}	
										else
										{							
											setMessage( "GO!" );
											testStatus = 2;
											raced = 1;
							
											player.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
								
											//----Wake up A.I-bot
											if (raceBot4)
											if (raceBot4.car)
												raceBot4.car.queueEvent( null, GameType.EVENT_COMMAND, "start" );
												raceBot4.driveStraightTo( new Vector3(-68.213, 11.820, 555.335) ); //CHANGE THIS FOR DRAG
										}
									}
								}	
							}
						}
					}
				}
			}	
		}*/
		
	}
	
	public void event_handlerFinish( GameRef obj_ref, int event, String param )
	{
		int	id = param.token(0).intValue();
		float	time = System.simTime() - testStartTime;
		if (id == player.car.id() && finished == 0)
		{
			actRound = null;
			messageText1.changeText( String.timeToString( time, String.TCF_NOHOURS ) + " s" );
			if( player.car.bestTestTrackTime2 > time || player.car.bestTestTrackTime2 < 0.10 )
			{
				player.car.bestTestTrackTime2_speedSq = player.car.getSpeedSquare();
				player.car.bestTestTrackTime2 = time;
				finished = 1;
			}
		}
		
		if (id == raceBot4.car.id())
		{
			messageText2.changeText( "Opponent time: " + String.timeToString( time, String.TCF_NOHOURS ) + " s" );
			if (raceBot4.car)
				raceBot4.driveStraightTo( new Vector3(-68.213, 11.820, 555.335) );
				raceBot4.car.queueEvent( null, GameType.EVENT_COMMAND, "brake" );
		}
	}
	
	/*public void handleEvent( GameRef obj_ref, int event, String param )
	{
		if( event == EVENT_COLLISION )// if any player car collision
   		{
			if( raceBot.car && raceBot.car.id() == param.token(0).intValue())// if player's car hit raceBot.car
			{
				raceBot.stopCar( player.car );
				if(nav) mRaceBot = nav.addMarker( Marker.RR_POLICE, raceBot.car );
			}
                        if( raceBot2.car && raceBot2.car.id() == param.token(0).intValue())// if player's car hit raceBot2.car
			{
				raceBot2.stopCar( player.car );
				if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR2, raceBot2.car );
			}
                        if( raceBot3.car && raceBot3.car.id() == param.token(0).intValue())// if player's car hit raceBot3.car
			{
				raceBot3.stopCar( player.car );
				if(nav) mRaceBot = nav.addMarker( Marker.RR_CAR3, raceBot3.car );
			}
		}
	}*/

	public void animate()
	{
		super.animate();
		
		if( TestStatus > 0 )
		{
			float	time = System.simTime() - StartTime;
			current_time_text.changeText( "Current Time: " + String.timeToString( time, String.TCF_NOHOURS ) );

			if( LastCheckTime+600 < System.simTime() )// 600 sec wait - 10 minutes
			{// turn off and erase timer osd
				TestStatus = 0;
				current_time_text.changeText(null);
				best_time_text.changeText(null);
				last_time_text.changeText(null);
				//check_text.changeText(null);
				laps_text.changeText(null);
			}
			else
			if ( RaceOption == 3 ) //Circuit lap limiter
			{
				if( Laps == 4 )
				{
					setMessage( "Well Done!" );
					checkStart = -1;//erase GO! message
					TestStatus = -2;
					current_time_text.changeText(null);
					//check_text.changeText(null);
					laps_text.changeText(null);
				}
			}	
		}

		/*best_time_text.changeText( activeTrigger );// deboging
		if(player.car) // Position debuging text
		{
			best_time_text.changeText( "Pos: x" + player.car.getPos().x + ", y" + player.car.getPos().y + ", z" + player.car.getPos().z);
		}*/
		
		if ( RaceOption == 2 ) //Time Attack timer trigger
		{
			if( activeTrigger && activeTrigger == LoopRound.trigger.elementAt(0).trigger.id() )// Loop start/finish trigger
			{
				if( TestStatus == 0 && player.car.getSpeedSquare() > 0.1 )// crossed start lane
				{
					TestStatus = -1;// Started
				}	
				if( TestStatus == -1 )// started
				{
					setMessage( "Lap Start" );
					last_time_text.changeText( "Last Time: N/A" );
					LastCheckTime = System.simTime();
					LoopTest_Start(); //Start timer
				}
			}	
		}
	}
	
	public void StartMap()
	{
		RaceOption = 0;
		new Tsukuba_Circuit_Options().display();
	}
}
public class Tsukuba_Circuit_Options extends Dialog
{
	final static int	CMD_BACK = 15;
	final static int	CMD_OK	 = 16;
	final static int	CMD_GAMEMODE = 20;
	
	Menu	m;
	Style	Menu_Center, Menu_Left;

	int	CurrentMode;

	Button opt1;
	Button opt2;


	public Tsukuba_Circuit_Options()
	{
		super( GameLogic.player.controller, DF_MODAL|DF_DEFAULTBG|DF_HIGHPRI|DF_DARKEN, "TRACK OPTIONS", "" );
		
		Menu_Center = new Style( 0.50, 0.13, Frontend.mediumFont, Text.ALIGN_CENTER, Osd.RRT_TEST );
		
		m = osd.createMenu( Menu_Center, 0.0, -0.6, 0, Osd.MD_VERTICAL );
		opt1 = m.addItem( "Practice", CMD_GAMEMODE, "Choose gamemode." );

		CurrentMode = 1;
		Tsukuba_Circuit.RaceOption = 1;

		m = osd.createMenu( Menu_Center, -0.4, 0.9, 0, Osd.MD_HORIZONTAL );
		m.addItem( "OK", CMD_OK );
		
		m = osd.createMenu( Menu_Center, 0.4, 0.9, 0, Osd.MD_HORIZONTAL );
		m.addItem( "BACK", CMD_BACK );

		super.show();
	}
		
	public void osdCommand( int cmd )
	{
		if( cmd == CMD_GAMEMODE )
		{
			if( CurrentMode == 3 )
			{
				Tsukuba_Circuit.RaceOption = 1;
				opt1.changeLabelText( "Practice" );
				CurrentMode = 1;
			}
			else
			if( CurrentMode == 1 )
			{
				Tsukuba_Circuit.RaceOption = 2;
				opt1.changeLabelText( "Time Trial" );
				CurrentMode = 2;
			}
			else
			if( CurrentMode == 2 )
			{
				Tsukuba_Circuit.RaceOption = 3;
				opt1.changeLabelText( "Circuit Race" );
				CurrentMode = 3;
			}
			/*else
			if( CurrentMode == 3 )
			{
				Tsukuba_Circuit.RaceOption = 0;
				opt1.changeLabelText( "Drag Race" );
				CurrentMode = 0;
			}*/			
		}
		else
		if( cmd == CMD_BACK )
		{
			osd.hide();
			super.hide();
		}
		else
		if( cmd == CMD_OK )
		{
			osd.hide();
			super.hide();
			GameLogic.changeActiveSection( new Tsukuba_Circuit() );
		}
	}
}
