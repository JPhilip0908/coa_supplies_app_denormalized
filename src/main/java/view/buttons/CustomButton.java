package view.buttons;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.*;
import javax.swing.*;
import javax.swing.border.*;

import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.PropertySetter;

public class CustomButton extends JButton {
	
	private AnimationStyle animationHover;
	private AnimationStyle animationPress;
	private ButtonStyle style=ButtonStyle.COBALT;
	private ButtonColor currentStyle=new ButtonColor(ButtonStyle.COBALT);
	private int round=5;
	
	
	public CustomButton(){
		
		setContentAreaFilled(false);
		setBorder(new EmptyBorder(5,5,5,5));
		setForeground(Color.WHITE);
		setFocusPainted(false);
		initAnimation();
		
		addMouseListener(new MouseAdapter() {
			
			
			public void mouseEntered(MouseEvent me) {
				animationHover.start(currentStyle.bgHover,getStyle().bgHover);
			}
			
			public void mouseExited(MouseEvent me) {
				animationHover.start(currentStyle.bgHover,getStyle().background);
			}
			
			public void mousePressed(MouseEvent me) {
				animationPress.start(currentStyle.background,getStyle().bgPress);
			}
			
			public void mouseReleased(MouseEvent me) {
				animationPress.start(currentStyle.background,getStyle().background);
			}
			
			
		});
		
	}
	public ButtonStyle getStyle() {
		return style;
	}
	
	public void setStyle(ButtonStyle style) {
		this.style=style;
		if(this.style!=style) {
			this.style=style;
			animationHover.stop();
			animationPress.stop();
			currentStyle.changeStyle(style);
			setForeground(style.foreground);
		}
	}
	
	public int getRound() {
		return round;
	}
	
	public void setRound(int round) {
		this.round=round;
		repaint();
	}
	
	
	private void initAnimation() {
		animationHover=new AnimationStyle(300,currentStyle,"bgHover");
		animationHover.addTarget(new TimingTargetAdapter() {
			@Override
			public void timingEvent(float fraction) {
				repaint();
			}
		});
		
		animationPress=new AnimationStyle(200,currentStyle,"background");
		animationPress.addTarget(new TimingTargetAdapter() {
			@Override
			public void timingEvent(float fraction) {
				repaint();
			}
		});
	}
	@Override
	public void paintComponent(Graphics grphcs) {
		
		
		Graphics2D g2=(Graphics2D)grphcs.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		int x=0;
		int y=0;
		int width=getWidth();
		int height=getHeight();
		
		Area area=new Area(new RoundRectangle2D.Double(x,y,width,height,round,round));
		g2.setColor(currentStyle.background);
		g2.fill(area);
		
		area.subtract(new Area(new RoundRectangle2D.Double(x,y,width,height-2,round,round)));
		g2.setColor(currentStyle.bgHover);
		g2.fill(area);
		g2.dispose();
		
		super.paintComponent(grphcs);
	}
	
	 public enum ButtonStyle {
	        PRIMARY(new Color(0, 172, 126), new Color(238, 238, 238), new Color(2, 111, 82), new Color(4, 205, 151)),
	        SECONDARY(new Color(203, 209, 219), new Color(58, 70, 81), new Color(81, 92, 108), new Color(230, 239, 255)),
	        DESTRUCTIVE(new Color(255, 138, 48), new Color(238, 238, 238), new Color(198, 86, 0), new Color(255, 161, 90)),
		 	DARK(new Color(0, 0, 0), new Color(238, 238, 238), new Color(100, 100,100 ), new Color(255, 255, 255)),
		 	COBALT(new Color(0,80,181), new Color(238, 238, 238), new Color(100, 100,100 ), new Color(255, 255, 255));

	      private  ButtonStyle(Color background, Color foreground, Color bgHover, Color bgPress) {
	            this.background = background;
	            this.foreground = foreground;
	            this.bgHover = bgHover;
	            this.bgPress = bgPress;
	        }
	        private Color background;
	        private Color foreground;
	        private Color bgHover;
	        private Color bgPress;
	    }
	 
	protected class ButtonColor{
		
		private Color background;
		private Color foreground;
		private Color bgHover;
		private Color bgPress;
	
		public ButtonColor() {}
		
		public ButtonColor(ButtonStyle style) {
			changeStyle(style);
		}
		 
		public Color getBackground() {
		return background;
		}
		public void setBackground(Color background) {
			this.background = background;
		}
		public Color getForeground() {
			return foreground;
		}
		public void setForeground(Color foreground) {
			this.foreground = foreground;
		}
		public Color getBgHover() {
			return bgHover;
		}
		public void setBgHover(Color bgHover) {
			this.bgHover = bgHover;
		}
		public Color getBgPress() {
			return bgPress;
		}
		public void setBgPress(Color bgPress) {
			this.bgPress = bgPress;
		}
		
		
		private void changeStyle(ButtonStyle style) {
			this.background=style.background;
			this.foreground=style.foreground;
			this.bgHover=style.bgHover;
			this.bgPress=style.bgPress;
		}
	}
	
	class AnimationStyle {

        private final Animator animator;
        private final ButtonColor style;
        private final String property;
        private TimingTarget target;

        public AnimationStyle(int duration, ButtonColor style, String property) {
            this.style = style;
            this.property = property;
            this.animator = new Animator(duration);
            this.animator.setResolution(1);
        }

        public void start(Color... colors) {
            stop();
            animator.removeTarget(target);
            target = new PropertySetter(style, property, colors);
            animator.addTarget(target);
            animator.start();
        }

        public void addTarget(TimingTarget target) {
            animator.addTarget(target);
        }

        public void stop() {
            if (animator.isRunning()) {
                animator.stop();
            }
        }
    }
	
}