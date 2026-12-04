import { useEffect } from 'react';

/**
 * Custom hook to set document title dynamically.
 * Automatically appends " | UbsBlast" suffix.
 */
export function useDocumentTitle(title: string) {
  useEffect(() => {
    const previousTitle = document.title;
    document.title = `${title} | UbsBlast`;

    return () => {
      document.title = previousTitle;
    };
  }, [title]);
}
