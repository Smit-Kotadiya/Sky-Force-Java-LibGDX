package com.quantumcraft.skyteam;

public class ApproachTrack {

        private int planes;
        private boolean isPlane , atAirport;

        /*ApproachTrack takes three parameters: are there planes on the track, how many of them and are we on the last track*/
        public void setApproachTrack(boolean isPlane, int planes, boolean atAirport)
        {
            this.isPlane = isPlane;
            this.planes = planes;
            this.atAirport = atAirport;
        }


        /*Remove the plane from the track*/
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


