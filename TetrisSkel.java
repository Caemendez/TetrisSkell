import java.awt.*;
import java.awt.image.BufferStrategy;
import javax.swing.*;
import java.awt.event.*;


public class TetrisSkel extends JFrame implements KeyListener {

	
	private boolean ESCAPE_KEY_PRESSED = false;
	private boolean SPACE_KEY_PRESSED = false;
	private boolean LEFT_KEY_PRESSED = false;
	private boolean RIGHT_KEY_PRESSED = false;
	private boolean UP_KEY_PRESSED = false;
	private boolean DOWN_KEY_PRESSED = false;
	private boolean R_KEY_PRESSED = false;
	
	private final byte EMPTY_BLOCK = 0; 
	
	//private final int FULL_SCREEN_WIDTH = 640;
	//private final int FULL_SCREEN_HEIGTH = 480;
	
	private final int FULL_SCREEN_WIDTH = 1366;
	private final int FULL_SCREEN_HEIGTH = 768;
	
	//private final int FULL_SCREEN_BIT_PER_PIXEL = 16;
	//private final int FULL_SCREEN_REFRESH_RATE = 60;
	
	private final int FULL_SCREEN_BIT_PER_PIXEL = 32;
	private final int FULL_SCREEN_REFRESH_RATE = 50;
	
	private final int MAX_HORIZONTAL_BLOCKS = 4;
	private final int MAX_VERTICAL_BLOCKS = 2;
		
	private final int BLOCK_COUNT = 15;
		
	private byte [][][] block = { { {0,0,0,0}, //0
									{0,1,0,0}, 
									{0,0,1,0}, 
									{0,0,0,1} }, 
									
								  { {0,0,0,0}, //1
									{0,0,0,1}, 
									{0,0,1,0},
									{0,1,0,0} },
									  	
								  { {0,1,0,0}, //2
									{0,1,0,0}, 
									{0,1,0,0},
									{0,1,0,0} },   
									
								  { {0,0,0,0}, //3
									{0,0,0,0}, 
									{0,0,0,0},
									{1,1,1,1} },   
									
								  { {0,0,0,1}, //4
									{0,0,0,1}, 
									{0,0,0,1},
									{0,1,1,1} },   
								
								  { {0,0,0,0}, //5
									{1,0,0,0}, 
									{1,0,0,0},
									{1,1,1,1} },
									
								  { {1,1,1,0}, //6
									{1,0,0,0}, 
									{1,0,0,0},
									{1,0,0,0} },   
								
								  { {1,1,1,1}, //7
									{0,0,0,1}, 
									{0,0,0,1},
									{0,0,0,0} },
									
								  { {0,0,1,0}, //8
									{0,1,1,0}, 
									{0,0,1,0},
									{0,0,0,0} },   
								
								  { {0,0,0,0}, //9
									{0,1,0,0}, 
									{1,1,1,0},
									{0,0,0,0} },
									
								  { {1,0,0,0}, //10
									{1,1,0,0}, 
									{1,0,0,0},
									{0,0,0,0} },   
								
								  { {1,1,1,0}, //11
									{0,1,0,0}, 
									{0,0,0,0},
									{0,0,0,0} },
									
								  { {0,1,0,0}, //12
									{0,1,1,0}, 
									{0,0,1,0},
									{0,0,0,0} },
									
								  {	{0,1,1,0}, //13
									{1,1,0,0}, 
									{0,0,0,0},
									{0,0,0,0} },
								  
								  { {0,0,0,0}, //14
									{0,1,1,1}, 
									{0,1,1,1},
									{0,1,1,1} }
									
									}; 
									
									
	GraphicsDevice defaultGraphicsDevice = null;
	DisplayMode defaultDisplayMode = null;
	
	private boolean upKeyPressed = true;
	
	private int blockType=3;
	private int nextBlockType=4;
		
	private boolean isGameOver = false;
	private int gamePoints = 0;
	

	

	private byte [][] blockMap = new byte[ (block.length)*MAX_VERTICAL_BLOCKS ][(block[0].length) *MAX_HORIZONTAL_BLOCKS];
	private byte [][] screenMap = new byte[ (block.length)*MAX_VERTICAL_BLOCKS ][(block[0].length) *MAX_HORIZONTAL_BLOCKS];
	
	private int blockWidth = block[0][0].length;
	private int blockHeigth = block[0].length;
	
	private long blockTime = 0;
	private long blockTimeNow = 0;
	
	private int blockScreenWidth = 15;
	private int blockScreenHeigth = 15;
	
	
	private int blockMapWidth = blockMap[0].length;
	private int blockMapHeigth = blockMap.length;
	
	private int mapScreenX = ( (FULL_SCREEN_WIDTH/2) - ( (blockMapWidth * blockScreenWidth)/2) ) ;
	private int mapScreenY = 20;
	private int mapScreenWidth = blockMapWidth*blockScreenWidth;
	private int mapScreenHeigth = blockMapHeigth*blockScreenHeigth;
	
	private int statusBarX = mapScreenX + mapScreenWidth + blockScreenWidth;
	private int statusBarY = mapScreenY;
	private int statusBarWidth = (FULL_SCREEN_WIDTH-statusBarX) - blockScreenWidth;
 	private int statusBarHeigth = (FULL_SCREEN_HEIGTH/2);
 	
 	private int statusBarTextSize = 16;
 	private int statusBarDataTextSize = 28;
 	
	private int timeTick = 20;
	
	
	private int blockX = (int) (blockMapWidth/2);
	private int blockY = 0;
	
	private int gameLife = 3;
	private int gameLevel = 0;
	
	BufferStrategy bufferStrategy = null;
	Graphics graphics = null;
	
	Color BORDER_COLOR = Color.BLUE;
	Color blockColors[] = {Color.RED, Color.RED, Color.GREEN, Color.GREEN,  Color.BLUE, Color.BLUE, Color.BLUE, Color.BLUE, Color.CYAN,  Color.CYAN,  Color.CYAN,  Color.CYAN,Color.YELLOW, Color.YELLOW, Color.RED  };
	Color blockColorsDarker[] = {Color.RED.darker(), Color.RED.darker(), Color.GREEN.darker(), Color.GREEN.darker(),  Color.BLUE.darker(), Color.BLUE.darker(), Color.BLUE.darker(), Color.BLUE.darker(), Color.CYAN.darker(),  Color.CYAN.darker(),  Color.CYAN.darker(),  Color.CYAN.darker(),Color.YELLOW.darker(), Color.YELLOW.darker(), Color.RED.darker()  };
	
	
	
	public TetrisSkel(boolean fullScreen) {
	
		
		//super();
		GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
		GraphicsDevice gd = ge.getDefaultScreenDevice();
		DisplayMode dm = gd.getDisplayMode();
		
		this.defaultGraphicsDevice = gd;
		
		this.defaultDisplayMode = dm;
		
		this.addKeyListener(this);
		
		this.setUndecorated(true);
		
	    this.blockType = (int)(Math.random()*BLOCK_COUNT);
	    this.nextBlockType = (int)(Math.random()*BLOCK_COUNT);
		
		if(fullScreen==true) { 
			if( gd.isFullScreenSupported() ) {
				
				gd.setFullScreenWindow(this);
				gd.setDisplayMode( new DisplayMode(FULL_SCREEN_WIDTH,FULL_SCREEN_HEIGTH,FULL_SCREEN_BIT_PER_PIXEL,FULL_SCREEN_REFRESH_RATE) );
				
				//Agregado el 20-3-2017
				this.setLocationByPlatform(true);
				this.setExtendedState(JFrame.MAXIMIZED_BOTH);
				//
				this.setBackground(Color.BLACK);
				
			} else {
				
				System.out.println("Full screen mode not supported");
			}
		} else {
			
				
				this.setSize(1280,720);
				//this.setExtendedState(JFrame.MAXIMIZED_BOTH); 
				//this.setUndecorated(true);
				this.setVisible(true);
				//gd.setDisplayMode( new DisplayMode(FULL_SCREEN_WIDTH,FULL_SCREEN_HEIGTH,FULL_SCREEN_BIT_PER_PIXEL,FULL_SCREEN_REFRESH_RATE) );
				this.setBackground(Color.BLACK);
				this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
		}
		this.blockTimeNow = System.currentTimeMillis();
		
		
	}
	
	
	
	
	
	public void drawEntireGame() {
		
		this.createBufferStrategy(2);
		this.bufferStrategy = this.getBufferStrategy();
		this.graphics = this.bufferStrategy.getDrawGraphics();
		this.renderScreenMap(this.graphics);
		this.renderScreenBlock(this.graphics);
		
		
	}
	
	
	public void checkForTimeTickByLevel() {
		
		if(this.gameLevel>0 && this.gameLevel<=5) {
			
			this.timeTick = 1000;
			
		} else {
			
			this.timeTick = 700;
			
		}
	}
	
	
	public void checkBlocksPerLevel() {
		
		if(this.gameLevel>0 && this.gameLevel<=5) {
			
			if( this.blockType == 3) {
				
				this.blockType=5;
			}
			
			
			if(  this.nextBlockType == 3 ) {
				
				this.nextBlockType=5;
			}
			
			
		} 
		
		
	}
	
	
	
	public void gameLoop() {
		
		while(true) {
			
		this.checkForTimeTickByLevel();
			
			if( R_KEY_PRESSED ) {
			
				this.resetGame();
				R_KEY_PRESSED = false;
			}
			
			if( ESCAPE_KEY_PRESSED ) {
			
					defaultGraphicsDevice.setDisplayMode( defaultDisplayMode );
					ESCAPE_KEY_PRESSED = false;
					System.exit(0);
			
			}
			
			
			if( LEFT_KEY_PRESSED ) {
			
				if(!this.horizontalLeftCollitionDetection()) {
			
					this.blockX--;
						
				}
				
				LEFT_KEY_PRESSED = false;
			}
			
			
			
			if( RIGHT_KEY_PRESSED ) {
				
				if(!this.horizontalRightCollitionDetection()) {
			
					this.blockX++;
						
				}
				
		
				RIGHT_KEY_PRESSED = false;
			}
			
			
			
			if( UP_KEY_PRESSED ) {
				
				
				if( this.blockType == 0 && upKeyPressed==true) {
					
					this.blockType = 1;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 1 && upKeyPressed==true) {
					
					this.blockType = 0;
					upKeyPressed = false;
				}
				
				
				if( (this.blockType == 2) && (upKeyPressed==true) && (!horizontalLeftCollitionDetection()) && (!horizontalRightCollitionDetection()))  {
					
					this.blockType = 3;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 3 && upKeyPressed==true && (!verticalCollitionDetection())) {
					
					this.blockType = 2;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 4 && upKeyPressed==true) {
					
					this.blockType = 5;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 5 && upKeyPressed==true) {
					
					this.blockType = 6;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 6 && upKeyPressed==true) {
					
					this.blockType = 7;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 7 && upKeyPressed==true) {
					
					this.blockType = 4;
					upKeyPressed = false;
				}
			
				
				
				if( this.blockType == 8 && upKeyPressed==true && (!this.horizontalLeftCollitionDetection())) {
					
					this.blockType = 9;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 9 && upKeyPressed==true) {
					
					this.blockType = 10;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 10 && upKeyPressed==true && (!this.horizontalRightCollitionDetection()) ) {
					
					this.blockType = 11;
					upKeyPressed = false;
				}
				
				
				if( this.blockType == 11 && upKeyPressed==true && (!this.verticalCollitionDetection()) ) {
					
					this.blockType = 8;
					upKeyPressed = false;
				}
				
					
				if( this.blockType == 12 && upKeyPressed==true && (!this.verticalCollitionDetection()) ) {
					
					this.blockType = 13;
					upKeyPressed = false;
				}
				
					
				if( this.blockType == 13 && upKeyPressed==true && (!this.verticalCollitionDetection()) ) {
					
					this.blockType = 12;
					upKeyPressed = false;
				}
				
				upKeyPressed = true;
				
					
				
				UP_KEY_PRESSED = false;
			}
			
			
			if( DOWN_KEY_PRESSED ) {
				
				this.timeTick=this.timeTick/100;
				DOWN_KEY_PRESSED = false;
			}
			
			this.moveGameComponents();
		
			//this.renderScreenMap();
			//this.renderScreenBlock();
			
		//this.waitForTick(timeTick);
			
			
			
			this.showGameGraphics();
		
		}
		
		
	}
	
	
	
	public static void main(String args[]) {
		
		try{
	
			TetrisSkel sk = new TetrisSkel(false);
			sk.gameLoop();
			
		} catch(Exception e) {
			
			e.printStackTrace();
			System.exit(0);
		
		}
		
	
	}
	
	
	public void moveGameComponents()  {
		
		
		
		//this.blockY++;
		this.waitTickForDrop(this.timeTick);
		
			
		if( this.verticalCollitionDetection( ) ) {
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
					
					if( this.block[this.blockType][yy][xx] != this.EMPTY_BLOCK ) {
					
						this.blockMap[this.blockY+yy][this.blockX+xx] = (byte) ((this.block[this.blockType][yy][xx] * (byte)this.blockType)+1);
						
					
					}
					
				}
			}
		
			this.blockType= this.nextBlockType;
			this.nextBlockType = (int)(Math.random()*BLOCK_COUNT);
			this.blockY=0;
			this.blockX = (int) (this.blockMapWidth/2);
			
			if( this.gameLevel >= 0 && this.gameLevel <=5) {
					
					this.gamePoints = this.gamePoints + (50*this.blockType);
				
			} else {
					
					this.gamePoints = this.gamePoints+ (100*this.blockType);
			}
			
				
		}
		
	
	
	
	
		
		
	}
	
	
	public boolean verticalCollitionDetection() {
		
		 
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
					
			
					//If the actual cheked block is not an empty block, then...
					if( this.block[this.blockType][yy][xx]!= this.EMPTY_BLOCK) {
						
						if( ( (yy+1) < this.blockHeigth ) && ( ( this.blockY + yy+1) < this.blockMapHeigth) ) {
						
							if ( this.block[this.blockType][yy+1][xx]==this.EMPTY_BLOCK) {
								
								if( this.blockMap[this.blockY + yy + 1][this.blockX + xx]!=this.EMPTY_BLOCK ) {
									
									return true;
								}
								
							}
						
						} else if( ( ( this.blockY + yy+1) == this.blockMapHeigth)   ) {
							
							return true;
							
						}
						
						if( ( (yy+1) >= this.blockHeigth ) && ( ( this.blockY + yy+1) < this.blockMapHeigth) ) {
							
							if( this.blockMap[this.blockY + yy + 1][ this.blockX + xx]!=this.EMPTY_BLOCK) {
									
									return true;
							}
						
						}
						
						
						 
						
						
					} 
					
				
				}
			}
		
			
		 	  
		
		
		return false;
		
	}
	
	
	
	
	
	
	public boolean horizontalRightCollitionDetection() {
		
		
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
				
					if( this.block[this.blockType][yy][xx] != this.EMPTY_BLOCK ) {
					
					
						if( ((xx+1) >= this.blockWidth) && ( ( this.blockX + xx+1) >= this.blockMapWidth)  ) {
																	
							return true;
								
						} else if( ( (xx+1) >= this.blockWidth) && (this.blockMap[this.blockY + yy ][ this.blockX + xx+1]!=this.EMPTY_BLOCK) ) {
															
							return true;
						
						} else if( ((xx+1) < this.blockWidth) && ( ( this.blockX + xx+1) >= this.blockMapWidth)  ) {							
					
							return true;							
							
						} else if( ((xx+1) < this.blockWidth) &&  (this.blockMap[this.blockY + yy ][this.blockX + xx+1]!=this.EMPTY_BLOCK) ) {
							
							if( this.blockMap[this.blockY + yy ][this.blockX + xx]!=this.EMPTY_BLOCK) {
							
								return true;
							
							}
						
						}						
					
					
					}
					
				}
				
			}
		return false;
		
		
	}
	
	
	public void checkAndDestroyFilledMapLines(Graphics g) {
	
		int width = this.blockMapHeigth;
		for(int yy=0; yy<width; yy++ ) {
			
			if( this.checkFilledMapLine(yy) ) {
				
				for(int xx=0; xx<this.blockMapWidth; xx++) {
				  
				   this.blockMap[yy][xx] = this.EMPTY_BLOCK;
				
				}
				
				
				for(int ryy=yy; ryy>0; ryy-- ) {
					
					for(int rxx=0; rxx<this.blockMapWidth; rxx++) {
						
						this.blockMap[ryy][rxx] = this.blockMap[ryy-1][rxx];
						this.blockMap[ryy-1][rxx] = this.EMPTY_BLOCK;
							
					}
					
				}
				
				if( this.gameLevel >= 0 && this.gameLevel <=5) {
					
					this.gamePoints = this.gamePoints+1000;
				
				} else {
					
					this.gamePoints = this.gamePoints+ (1000*this.gameLevel);
				}
				
				
			}
		
		}
	
	}
	
	public boolean checkFilledMapLine(int yy) {
		
		byte lineMap[] = this.blockMap[yy];
		
		for(int xx=0; xx<lineMap.length; xx++) {
			
			if( lineMap[xx]==this.EMPTY_BLOCK ) {
				
				return false;
			}
		
		}
		
		return true;
	}
	
	public boolean horizontalLeftCollitionDetection() {
		
			
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
				
					if( this.block[this.blockType][yy][xx] != this.EMPTY_BLOCK ) {
					
					
					
					
						if( ( (xx-1)  < 0 ) && ( (this.blockX + (xx-1) ) < 0) ) {
							
							
							return true;
							
						} else if ( ( (xx-1)  < 0 ) && ( this.blockMap[this.blockY + yy ][ this.blockX + (xx-1)]!=this.EMPTY_BLOCK )    ) {
							
						
							return true;
							
						} else if ( ( (xx-1)  >= 0 ) && ( (this.blockX + (xx-1) ) < 0) ) {
							
								return true;
						
							
						} else if(  ( (xx-1)  >= 0 ) && ( this.blockMap[blockY + yy ][ blockX + (xx-1)]!=this.EMPTY_BLOCK )  ) {
							
							if( (this.block[this.blockType][yy][xx-1]==this.EMPTY_BLOCK) ) {
							
					
								return true;
							
							}
						
						}
						
						
						
					
					}
					
				}
				
			}
		return false;
		
		
	}
	
	
	
	public void renderScreenBlock(Graphics g) {
		
		
		
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
					
					if( this.block[this.blockType][yy][xx] != this.EMPTY_BLOCK ) {
					
						g.setColor(blockColors[this.blockType]);
						g.fillRect( (this.blockX*this.blockScreenWidth) + (this.mapScreenX + (xx*this.blockScreenWidth)), (this.blockY*this.blockScreenHeigth) + (this.mapScreenY + (yy*this.blockScreenHeigth)), this.blockScreenWidth, this.blockScreenHeigth );
						
						g.setColor(blockColorsDarker[this.blockType]);
						g.drawRect( (this.blockX*this.blockScreenWidth) + (this.mapScreenX + (xx*this.blockScreenWidth)), (this.blockY*this.blockScreenHeigth) + (this.mapScreenY + (yy*this.blockScreenHeigth)), this.blockScreenWidth, this.blockScreenHeigth );
					
					}
					
				}
			}
		
	}
	
	
	public void renderScreenMap(Graphics g) {
		
		
		 //g.drawString("blockX = " + blockX, 10,10);
		 
			for(int yy=0; yy<this.blockMapHeigth; yy++) {
				
				for(int xx=0; xx<this.blockMapWidth ; xx++) {
					
					if( this.blockMap[yy][xx] != EMPTY_BLOCK ) {
					
						g.setColor( (this.blockColors[this.blockMap[yy][xx] -1]) );
				
						g.fillRect( this.mapScreenX + (xx*this.blockScreenWidth), this.mapScreenY + (yy*this.blockScreenHeigth), this.blockScreenWidth, this.blockScreenHeigth );
				
						g.setColor(blockColorsDarker[this.blockMap[yy][xx] -1]);
				
						g.drawRect( this.mapScreenX + (xx*this.blockScreenWidth), this.mapScreenY + (yy*this.blockScreenHeigth), this.blockScreenWidth, this.blockScreenHeigth );
				
						
					} else {
						
						g.setColor(Color.BLACK);
					
						g.fillRect( this.mapScreenX + (xx*this.blockScreenWidth), this.mapScreenY + (yy*this.blockScreenHeigth), this.blockScreenWidth, this.blockScreenHeigth );
				
					}
					
				}
			}
			
			g.setColor(Color.GRAY);
			g.drawRect( this.mapScreenX-1, this.mapScreenY-1, (this.blockMapWidth*this.blockScreenWidth)+2, (this.blockMapHeigth*this.blockScreenHeigth)+2);
			g.setColor(Color.GRAY.darker());
			g.drawRect( this.mapScreenX-2, this.mapScreenY-2, (this.blockMapWidth*this.blockScreenWidth)+3, (this.blockMapHeigth*this.blockScreenHeigth)+3);
			
			
	}
	
	







	public void showGameGraphics() {
		
		this.createBufferStrategy(2);
		this.bufferStrategy = this.getBufferStrategy();
		this.graphics = this.bufferStrategy.getDrawGraphics();
		this.renderScreenMap(this.graphics);
		this.renderScreenBlock(this.graphics);
		this.checkAndDestroyFilledMapLines(this.graphics);
		
		
		//this.printPoints(this.graphics);
		this.renderStatusBar(this.graphics);
		
		
		boolean isGameOver = this.processGameOver(this.graphics);
		//this.printGameOver(this.graphics);
		this.graphics.dispose();
		this.bufferStrategy.show();
		
		if( isGameOver) {
			
			isGameOver = false;
			this.resetGame();
		}
		
		Toolkit.getDefaultToolkit().sync();
		
		if( isGameOver) {
			
			isGameOver = false;
			this.resetGame();
			this.waitForTick(2000);
		}
	
	}


	public void keyPressed(KeyEvent ke) {
	
		if( ke.getKeyCode() == KeyEvent.VK_ESCAPE ) {
			
			this.ESCAPE_KEY_PRESSED = true;
		
		}
	
	
		if( ke.getKeyCode() == KeyEvent.VK_SPACE ) {
			
			this.SPACE_KEY_PRESSED = true;
		
		}
		
		if( ke.getKeyCode() == KeyEvent.VK_LEFT) {
			
			this.LEFT_KEY_PRESSED = true;
		
		}
		
		
		if( ke.getKeyCode() == KeyEvent.VK_RIGHT ) {
			
			this.RIGHT_KEY_PRESSED = true;
		
		}
	
		if( ke.getKeyCode() == KeyEvent.VK_DOWN ) {
			
			this.DOWN_KEY_PRESSED = true;
		
		}
	
		
		if( ke.getKeyCode() == KeyEvent.VK_UP ) {
			
			this.UP_KEY_PRESSED = true;
		
		}
	
	
		if( (ke.getKeyCode() == KeyEvent.VK_R)  ) {
			
			this.R_KEY_PRESSED = true;
		
		}
	}


	public void keyTyped(KeyEvent ke) {
		
		/*
		if( ke.getKeyCode() == KeyEvent.VK_ESCAPE ) {
			
			this.ESCAPE_KEY_PRESSED = true;
		
		}
	
	
		if( ke.getKeyCode() == KeyEvent.VK_SPACE ) {
			
			this.SPACE_KEY_PRESSED = true;
		
		}
		
		if( ke.getKeyCode() == KeyEvent.VK_LEFT) {
			
			this.LEFT_KEY_PRESSED = true;
		
		}
		
		
		if( ke.getKeyCode() == KeyEvent.VK_RIGHT ) {
			
			this.RIGHT_KEY_PRESSED = true;
		
		}
	
		if( ke.getKeyCode() == KeyEvent.VK_DOWN ) {
			
			this.DOWN_KEY_PRESSED = true;
		
		} */
	
	
	}


	public void keyReleased(KeyEvent ke) {
		
		
	}
	
	
	public void waitForTick(long time) {
		
		long now = System.currentTimeMillis();
		
		while( (System.currentTimeMillis()-now)<time ) {
			
		
			
		}
				
	}


	public void waitTickForDrop(long time) {
		
		
		if( (System.currentTimeMillis()-this.blockTimeNow)>=time) {
			
		 this.blockTimeNow = System.currentTimeMillis();
			this.blockY++;
				
		}
				
	}

    public void resetGame() {
		
		
		this.blockY=0;
		this.blockX = (int) (this.blockMapWidth/2);
		this.blockType= (int)(Math.random()*this.BLOCK_COUNT);
		
			if(this.gameLife==0) {
				this.gamePoints = 0;
				this.gameLevel = 0;
			}
		
		this.gameLife = 3;
		
		this.deleteMap();
		
	}
	
	
	public void deleteMap(){
		
			for(int yy=0; yy<this.blockMapHeigth; yy++) {
				
				for(int xx=0; xx<this.blockMapWidth ; xx++) {
					
					this.blockMap[yy][xx] = EMPTY_BLOCK;
				}
			}
			
	}
	
	
	
	public boolean processGameOver(Graphics g) {
		
		if(this.verticalCollitionDetection() && (this.blockY==0) ) {
			
			this.gameLife--;
			
			if(gameLife<0) {
			
				this.gameLife = 3;
				this.gamePoints = 0;
					
			}
			
			this.printGameOver(g);
			
			return true;
		}
		
		return false;
	}


	public void renderStatusBar(Graphics g) {
		
		String stringPoints = "" + gamePoints;
		int stringSize = stringPoints.length();
		//g.setColor(Color.BLACK);
		//g.fillRect( (int) (mapScreenX+this.blockScreenWidth) + (blockMapWidth*this.blockScreenWidth), (int) (mapScreenY + blockScreenHeigth),    ,  blockScreenHeigth );
		
		g.setColor(Color.GRAY.darker());
		g.drawRect( this.statusBarX-1, this.statusBarY-1, this.statusBarWidth+1, this.statusBarHeigth+1);
		
		g.setColor(Color.GRAY);
		g.drawRect( this.statusBarX, this.statusBarY, this.statusBarWidth, this.statusBarHeigth );
		
		g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("Points", this.statusBarX+8, this.statusBarY + (this.statusBarTextSize*1) );
		
		g.setColor(Color.BLUE);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString(stringPoints,this.statusBarX +this.statusBarTextSize, this.statusBarY + (this.statusBarTextSize*2)  );
		
		g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("Level", this.statusBarX+8, this.statusBarY + (this.statusBarTextSize*3) );
		
		g.setColor(Color.BLUE);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("" + this.gameLevel,this.statusBarX +this.statusBarTextSize, this.statusBarY + (this.statusBarTextSize*4)  );
		
		g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("Life", this.statusBarX+8, this.statusBarY + (this.statusBarTextSize*5) );
		
		g.setColor(Color.BLUE);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("" + this.gameLife,this.statusBarX +this.statusBarTextSize, this.statusBarY + (this.statusBarTextSize*6) );
		
		g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, this.statusBarTextSize) );
		g.drawString("Next", this.statusBarX+8, this.statusBarY + (this.statusBarTextSize*7));
		
		this.renderNextBlock(this.graphics, this.statusBarX+16, this.statusBarY + + (this.statusBarTextSize*8));
		
	}

	public void printPoints(Graphics g) {
		
		String stringPoints = "" + gamePoints;
		int stringSize = stringPoints.length();
		//g.setColor(Color.BLACK);
		//g.fillRect( (int) (mapScreenX+this.blockScreenWidth) + (blockMapWidth*this.blockScreenWidth), (int) (mapScreenY + blockScreenHeigth),    ,  blockScreenHeigth );
		
		g.setColor(Color.GRAY.darker());
		g.drawRect((int) ( (this.mapScreenX+this.blockScreenWidth*3) + (this.blockMapWidth*this.blockScreenWidth) )-1, this.mapScreenY-1, (this.FULL_SCREEN_WIDTH/4 - (this.blockScreenWidth))+1, (this.mapScreenHeigth/2)+1 );
		
		g.setColor(Color.GRAY);
		g.drawRect((int) (this.mapScreenX+this.blockScreenWidth*3) + (this.blockMapWidth*this.blockScreenWidth), this.mapScreenY, this.FULL_SCREEN_WIDTH/4 - (this.blockScreenWidth), (this.mapScreenHeigth/2) );
		
		g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, 16) );
		g.drawString("Points", (int) ( (this.mapScreenX+this.blockScreenWidth*3) + (this.blockMapWidth*this.blockScreenWidth) ) +1 , (int) (this.mapScreenY + this.blockScreenHeigth) +2  );
		
		g.setColor(Color.BLUE);
		g.setFont( new Font("Monospaced", Font.BOLD, 28) );
		g.drawString(stringPoints, (int) (this.mapScreenX+this.blockScreenWidth*3) + (this.blockMapWidth*this.blockScreenWidth), (int) (this.mapScreenY + this.blockHeigth*this.blockScreenHeigth) + this.blockScreenHeigth );
		
	}


	public void renderNextBlock(Graphics g, int x, int y) {
		
			int nextBlockX = 0;
			//int nextBlockX = (int) (this.mapScreenX+this.blockScreenWidth*3) + (this.blockMapWidth*this.blockScreenWidth);
			int nextBlockY = 40;
		
			for(int yy=0; yy<this.blockHeigth; yy++) {
				
				for(int xx=0; xx<this.blockWidth; xx++) {
					
					if( this.block[this.nextBlockType][yy][xx] != this.EMPTY_BLOCK ) {
					
						g.setColor(blockColors[this.nextBlockType]);
						g.fillRect( x + (xx*this.blockScreenWidth) ,  y +  (yy*this.blockScreenHeigth), this.blockScreenWidth, this.blockScreenHeigth );
						
						g.setColor(blockColorsDarker[this.nextBlockType]);
						g.drawRect( x + (xx*this.blockScreenWidth) ,  y +  (yy*this.blockScreenHeigth), this.blockScreenWidth, this.blockScreenHeigth );
					
					}
					
				}
			}
			
	}
	
	
	public void printGameOver(Graphics g) {
		
		String stringGameOver = "Game Over";
		int stringSize = stringGameOver.length();
		//g.setColor(Color.BLACK);
		//g.fillRect( (int) (mapScreenX+this.blockScreenWidth) + (blockMapWidth*this.blockScreenWidth), (int) (mapScreenY + blockScreenHeigth),    ,  blockScreenHeigth );
	g.setColor(Color.RED);
		g.setFont( new Font("Monospaced", Font.BOLD, 16) );
		g.drawString(stringGameOver, (int) (this.mapScreenX+ ((this.blockMapWidth*this.blockScreenWidth)/2)- ( (stringSize*this.blockScreenWidth)/2) ), (int) (this.mapScreenY + ((this.blockMapHeigth*this.blockScreenHeigth)) ));
		
	}
	
}