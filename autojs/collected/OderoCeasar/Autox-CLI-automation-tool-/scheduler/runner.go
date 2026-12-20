package scheduler

import "sync"



type Job func() error


func RunParallel(jobs []Job, workers int) error {
	jobCh := make(chan Job)
	errCh := make(chan error, 1)

	var wg sync.WaitGroup


	worker := func() {
		defer wg.Done()
		for job := range jobCh {
			if err := job(); err != nil {
				select {
				case errCh <- err:
				default:
				}
				return 
			}
		}
	}

	for i := 0; i < workers; i++ {
		wg.Add(1)
		go worker()
	}

	for _, job := range jobs {
		select {
		case jobCh <- job:
		case err := <-errCh:
			close(jobCh)
			wg.Wait()
			return err
		}
	}

	close(jobCh)
	wg.Wait()
	return nil
}