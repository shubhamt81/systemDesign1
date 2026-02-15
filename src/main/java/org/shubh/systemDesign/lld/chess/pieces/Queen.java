package org.shubh.systemDesign.lld.chess.pieces;

import org.shubh.systemDesign.lld.chess.Box;
import org.shubh.systemDesign.lld.chess.Piece;

public class Queen extends Piece {

    public Queen(Box currentBox, boolean isWhite, boolean isAlive) {
        super(currentBox, isWhite, isAlive);
    }

    @Override
    public boolean isMoveAllowed(Box endBox) {
        Box currentBox=this.getCurrentBox();
        if(endBox.getPiece()!=null && endBox.getPiece().getIsWhite()==currentBox.getPiece().getIsWhite()){
            return false;
        }
        return endBox.getX()==currentBox.getX() || endBox.getY()==currentBox.getY();
    }
    
}
