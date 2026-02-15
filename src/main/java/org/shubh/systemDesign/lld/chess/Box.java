package org.shubh.systemDesign.lld.chess;

public class Box {
    private final int x;
    private final int y;
    private Piece piece;
    public Box(int x,int y,Piece piece){
        this.x=x;
        this.y=y;
        this.piece=piece;
    }
    public int getX(){
        return this.x;
    }
    public int getY(){
        return this.y;
    }
    public Piece getPiece(){
        return this.piece;
    }
    public void setPiece(Piece piece){
        this.piece=piece;
    }
    
}
