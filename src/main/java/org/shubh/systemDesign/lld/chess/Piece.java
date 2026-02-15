package org.shubh.systemDesign.lld.chess;

public abstract class Piece {
    private final Box currentBox;
    private final boolean isWhite;
    private final boolean isAlive;
    protected Piece(Box currentBox,boolean isWhite,boolean isAlive){
        this.currentBox=currentBox;
        this.isAlive=isAlive;
        this.isWhite=isWhite;
    }
    public boolean getIsWhite(){
        return this.isWhite;
    }
    public boolean getIsAlive(){
        return this.isAlive;
    }
    public Box getCurrentBox(){
        return this.currentBox;
    }
    public abstract boolean isMoveAllowed(Box endBox);
}
