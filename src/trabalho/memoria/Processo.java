package trabalho.memoria;

import java.awt.Color;
import javax.swing.JProgressBar;

/* Classe Processo e seus atributos */
public class Processo
{
    private static int auxId = 0;
    private int id = 0;
    private int size;
    private Color cor;

    private int endereço;
    private int posfinal = endereço+size;
    public JProgressBar jb = null;
    private long time;
    private long startTime;
    
    
    public Processo(int size, Color cor, long time)
    {
        auxId++;
        id = auxId;
        this.size = size;
        this.cor = cor;
        this.endereço = -1;
        this.time = time;
    }
    
    public Processo(Processo processo, JProgressBar jb)
    {
        this.id = processo.id;
        this.size = processo.size;
        this.cor = processo.cor;
        this.endereço = processo.endereço;
        this.time = processo.time;
        this.jb = jb;
        this.startTime = System.currentTimeMillis();
    }
    
    public int getId()
    {
        return id;
    }
    
    public int getSize()
    {
        return size;
    }
    
    public Color getCor()
    {
        return cor;
    }
    
    public int getEndereço()
    {
        return endereço;
    }
    
    public void setEndereço(int endereço)
    {
        this.endereço = endereço;
    }
    
    public JProgressBar getJb() 
    {
        return jb;
    }
    
    public void setJb(JProgressBar jb) 
    {
        this.jb = jb;
    }
    
    public long getTime()
    {
        return time;
    }
    
    public long getStartTime()
    {
        return this.startTime;
    }
    

}
