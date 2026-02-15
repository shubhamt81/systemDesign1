package org.shubh.systemDesign.lld.chess.pieces;
import org.shubh.systemDesign.lld.chess.Box;
import org.shubh.systemDesign.lld.chess.Piece;

public class Pawn extends Piece {
    
    public Pawn(Box currentBox, boolean isWhite, boolean isAlive) {
        super(currentBox, isWhite, isAlive);
    }

    @Override
    public boolean isMoveAllowed(Box endBox){
        Box currentBox=this.getCurrentBox();
        if(endBox.getPiece()!=null && endBox.getPiece().getIsWhite()==currentBox.getPiece().getIsWhite()){
            return false;
        }
        return (endBox.getY()-currentBox.getY()==1 && endBox.getX()-endBox.getX()<=1);
    }
}
