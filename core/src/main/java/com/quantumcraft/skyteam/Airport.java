package com.quantumcraft.skyteam;

public class Airport {

    public String name;
    private ApproachTrack[] approach;
    ApproachTrack nearestPlane;
    private int index;
    private int currpos;


    Airport()
    {
        this.name = "YUL - Montreal-Tredeau";
        this.approach = new ApproachTrack[7];

        for(int i=0; i<7; i++)
        {
            approach[i] = new ApproachTrack();
        }
        this.approach[0].setApproachTrack(false,0, false);
        this.approach[1].setApproachTrack(false,0, false);
        this.approach[2].setApproachTrack(true, 1, false);
        this.approach[3].setApproachTrack(true, 2, false);
        this.approach[4].setApproachTrack(true, 1, false);
        this.approach[5].setApproachTrack(true, 3, false);
        this.approach[6].setApproachTrack(true, 2, true);
        currpos=0;

        findNearestPlane();
    }
    public void setApproachTarck_Canada() //Difficulty Level: Intermediate
    {
        this.name = "YUL - Montreal-Tredeau";
        this.approach = new ApproachTrack[7];

        for(int i=0; i<7; i++)
        {
            approach[i] = new ApproachTrack();
        }
        this.approach[0].setApproachTrack(false,0, false);
        this.approach[1].setApproachTrack(false,0, false);
        this.approach[2].setApproachTrack(true, 1, false);
        this.approach[3].setApproachTrack(true, 2, false);
        this.approach[4].setApproachTrack(true, 1, false);
        this.approach[5].setApproachTrack(true, 3, false);
        this.approach[6].setApproachTrack(true, 2, true);
        currpos=0;

        findNearestPlane();
    }

    public void setApproachTrack_Auckland()  //Difficulty Level: Easy
    {
        this.name = "ACK - Auckland";
        this.approach = new ApproachTrack[7];

        for(int i=0; i<7; i++)
        {
            approach[i] = new ApproachTrack();
        }
        this.approach[0].setApproachTrack(false,0, false);
        this.approach[1].setApproachTrack(false, 0, false);
        this.approach[2].setApproachTrack(true, 1, false);
        this.approach[3].setApproachTrack(true, 2, false);
        this.approach[4].setApproachTrack(true, 1, false);
        this.approach[5].setApproachTrack(false, 0, false);
        this.approach[6].setApproachTrack(true, 1, true);
        currpos=0;

        findNearestPlane();
    }

    public void setApproachTrack_New_Delhi() //Difficulty Level: Hard
    {
        this.name = "DEL - New Delhi";
        this.approach = new ApproachTrack[7];

        for(int i=0; i<7; i++)
        {
            approach[i] = new ApproachTrack();
        }
        this.approach[0].setApproachTrack(false,0, false);
        this.approach[1].setApproachTrack(true, 2, false);
        this.approach[2].setApproachTrack(false, 0, false);
        this.approach[3].setApproachTrack(true, 2, false);
        this.approach[4].setApproachTrack(true, 4, false);
        this.approach[5].setApproachTrack(true, 2, false);
        this.approach[6].setApproachTrack(true, 2, true);
        currpos=0;

        findNearestPlane();
    }



    /*finds the next nearest collison*/

    public void findNearestPlane()
    {
        for(; index < approach.length;index++)
        {
            if (approach[index].isPlane() == true) {
                nearestPlane = approach[index];
                break;
            }
        }
        nearestPlane = null;
        System.out.println("The Runway is Clear!");
    }


    /*finds the distance(Approach Track) to next nearest collison*/
    public String getDistancetoNearestPlane(int roundNumber)
    {
        if(approach[index].isPlane() == true)
        {
            return "There is a possibility of Collison " + (index - roundNumber) + " steps away";
        }
        else
        {
            return "Runway is Clear for Landing";
        }

    }

    public ApproachTrack[] getApproach()
{
    return approach;
}

    /*Removes Plane*/
    public void setapproach(int val){

        if(val-1<=(6-currpos)) {
            System.out.println("before removing planes"+approach[currpos+val-1].getPlanes());
            approach[currpos+val-1].removePlane();
            System.out.println("after removing planes"+approach[currpos+val-1].getPlanes());
        }
    }

    public int getapproachplanes(int i){
    return approach[i].getPlanes();
}


    public void setcurrpos(int i){
    currpos=currpos+ i;
}

    public int getcurrpos(){
    return currpos;
}

    public ApproachTrack getcurrtrack(){
    return approach[currpos];
}

    public ApproachTrack getATrack(int index)
{
    return approach[index];
}

    public ApproachTrack getNearestPlane()
{
    return nearestPlane;
}


    /*Updates Approach Track*/
    public boolean advanceTrack(int currentTrack, int steps)
    {
        for(int i=1; i<=steps; i++)
        {
            if(approach[currentTrack + i].isPlane() || approach.length <= currentTrack + i)
            {
                return false;
            }

        }
        return true;
    }
}
