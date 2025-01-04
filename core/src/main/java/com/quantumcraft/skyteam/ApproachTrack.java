package com.quantumcraft.skyteam;

public class ApproachTrack {

        private int planes;
        private boolean isPlane , atAirport;

        public void setApproachTrack(boolean isPlane, int planes, boolean atAirport)
        {
            this.isPlane = isPlane;
            this.planes = planes;
            this.atAirport = atAirport;
        }


        public void removePlane()
        {
            if(planes>0){
            --planes;
        }

            if(planes == 0)
            {
                isPlane = false;
            }


        }

        public boolean isPlane()
        {
            return isPlane;
        }

        public int getPlanes()
        {
            return planes;
        }

        public boolean atAirport()
        {
            return atAirport;
        }

    }


