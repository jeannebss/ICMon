package ch.epfl.cs107.icmon.area;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.window.Window;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;

public class ICMonBehavior extends AreaBehavior {

    /**
     * Default ICMonBehavior Constructor
     *
     * @param window (Window): graphic context, not null
     * @param name   (String): name of the behavior image , not null
     */
    public ICMonBehavior(Window window, String name) {
        super(window, name);
        int height = getHeight();
        int width = getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                ICMonCellType color = ICMonCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICMonCell(x, y, color));
            }
        }
    }

    //Nested class for the WalkingType
    public enum AllowedWalkingType {
        NONE, // None
        SURF, // Only with surf
        FEET, // Only with feet
        ALL // All previous
    }

    //Nested class for the CellType
    public enum ICMonCellType {
        NULL(0, AllowedWalkingType.NONE),
        WALL(-16777216, AllowedWalkingType.NONE),
        BUILDING(-8750470, AllowedWalkingType.NONE),
        INTERACT(-256, AllowedWalkingType.NONE),
        DOOR(-195580, AllowedWalkingType.ALL),
        INDOOR_WALKABLE(-1, AllowedWalkingType.FEET),
        OUTDOOR_WALKABLE(-14112955, AllowedWalkingType.FEET),
        WATER(-16776961, AllowedWalkingType.SURF),
        GRASS(-16743680, AllowedWalkingType.FEET);

        // The int value of the CellType
        final int type;

        // The AllowedWalkingType of the CellType
        final AllowedWalkingType walkingType;

        /**
         * Default ICMonCellType Constructor
         *
         * @param type               (int): the int value of the CellType
         * @param allowedWalkingType (AllowedWalkingType): the AllowedWalkingType of the CellType
         */
        ICMonCellType(int type, AllowedWalkingType allowedWalkingType) {
            this.type = type;
            this.walkingType = allowedWalkingType;
        }

        /**
         * Method to get the CellType corresponding to the int value
         *
         * @param type (int): the int value of the CellType
         * @return (ICMonCellType): the CellType corresponding to the int value
         */
        public static ICMonCellType toType(int type) {
            for (ICMonCellType ict : ICMonCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            return NULL;
        }
    }

    // Nested class for the Cell
    public class ICMonCell extends AreaBehavior.Cell {

        // Type of the cell following the enum
        private final ICMonCellType type;

        //Indicates if the cell is already taken by an Interactable
        private boolean alreadyTaken = false;

        /**
         * Default ICMonCell Constructor
         *
         * @param x    (int): x coordinate of the cell
         * @param y    (int): y coordinate of the cell
         * @param type (EnigmeCellType), not null
         */
        public ICMonCell(int x, int y, ICMonCellType type) {
            super(x, y);
            this.type = type;
        }

        /**
         * Method to know if an Interactable can leave the cell
         *
         * @param entity (Interactable), not null
         * @return (boolean): true if the Interactable can leave the cell, false otherwise
         */
        @Override
        protected boolean canLeave(Interactable entity) {
            alreadyTaken = false;
            return true;
        }

        /**
         * Method to know if an Interactable can enter the cell
         *
         * @param entity (Interactable), not null
         * @return (boolean): true if the Interactable can enter the cell, false otherwise
         */
        @Override
        protected boolean canEnter(Interactable entity) {
            if (entity == null || type.walkingType == AllowedWalkingType.NONE || alreadyTaken) {
                return false;
            } else {
                if (entity.takeCellSpace()) {
                    alreadyTaken = true;
                }
                return true;
            }
        }

        /**
         * Method to know if a cell is interactable
         * It is the case here
         *
         * @return (boolean): true if the cell is interactable, false otherwise
         */
        @Override
        public boolean isCellInteractable() {
            return true;
        }

        /**
         * Method to know if a cell is view interactable
         * It is not the case here
         *
         * @return (boolean): true if the cell is view interactable, false otherwise
         */
        @Override
        public boolean isViewInteractable() {
            return false;
        }

        /**
         * Method to get the AllowedWalkingType of the cell
         *
         * @return (AllowedWalkingType): the AllowedWalkingType of the cell
         */
        public AllowedWalkingType walkingType() {
            return type.walkingType;
        }

        /**
         * Redirect the interaction to the ICMonInteractionVisitor
         *
         * @param v                 (AreaInteractionVisitor) : the visitor
         * @param isCellInteraction (boolean): whether or not the interaction is a cell interaction
         */
        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
            ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
        }
    }
}