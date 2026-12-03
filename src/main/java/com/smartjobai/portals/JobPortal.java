package com.smartjobai.portals;

import java.util.List;

import com.smartjobai.models.JobListing;
import com.smartjobai.models.JobSearchCriteria;

public interface JobPortal {

    /**
     * Returns the unique name of the job portal.
     */
    String getPortalName();

    /**
     * Searches for jobs using the supplied criteria.
     */
    List<JobListing> searchJobs(JobSearchCriteria criteria);
}