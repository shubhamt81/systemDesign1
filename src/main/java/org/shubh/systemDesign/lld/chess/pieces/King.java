package org.shubh.systemDesign.lld.chess.pieces;

import static java.lang.Math.abs;

import org.shubh.systemDesign.lld.chess.Box;
import org.shubh.systemDesign.lld.chess.Piece;

public class King extends Piece {

    public King(Box currentBox, boolean isWhite, boolean isAlive) {
        super(currentBox, isWhite, isAlive);
    }

    @Override
    public boolean isMoveAllowed(Box endBox) {
        Box currentBox=this.getCurrentBox();
        if(endBox.getPiece()!=null && endBox.getPiece().getIsWhite()==currentBox.getPiece().getIsWhite()){
            return false;
        }
        return (abs(endBox.getY()-currentBox.getY())==1 || abs(endBox.getX()-endBox.getX())==1);
    }
    
}
